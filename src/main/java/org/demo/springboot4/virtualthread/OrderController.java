package org.demo.springboot4.virtualthread;


import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository orderRepository;
    private final PaymentClientService paymentClientService;

    public OrderController(OrderRepository repository, PaymentClientService paymentClientService) {
        this.orderRepository = repository;
        this.paymentClientService = paymentClientService;
    }

    @GetMapping("/orders/{id}")
    public Order getOrder(@PathVariable Long id) throws NotFoundException {

        /* * 1. APPEL BASE DE DONNÉES (I/O BLOQUANT)
        * Avant : Ce thread de 1Mo de RAM restait figé en attendant la DB.
        * Maintenant : Le "Virtual Thread" est suspendu et libère le processeur
        * pour d'autres clients pendant l'attente. Le coût devient négligeable.
        */
        Order order = orderRepository.findById(id)
                .orElseThrow(NotFoundException::new);

        /* * 2. APPEL API EXTERNE (RÉSEAU BLOQUANT) Ici, on attend une réponse HTTP (souvent lent)
         * AVANT : thread lourd immobilisé. Trop d'appels simultanés faisaient tomber le serveur.
         * Maintenant : Le "Virtual Thread" est suspendu et libère le processeur
         * pour d'autres clients pendant l'attente. Le coût devient négligeable.
         */
        Payment payment = paymentClientService.getPayment(order.getId());

        // On retourne l'objet une fois que les ressources "gratuites" ont répondu
        return order;
    }

    /* * ✅ RÉSULTAT :
     * Le code est "impératif" (facile à lire/débugger) mais supporte une charge
     * massive (10x à 100x plus de requêtes simultanées) car l'attente ne coûte plus rien.
     */

}
