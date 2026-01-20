package org.demo.springboot4.observabilite;

import io.micrometer.observation.annotation.Observed;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user/observation")
public class UserHttpObservationController {

    private final UserHttpObservationService userHttpObservationService;

    // Spring injecte automatiquement le UserService ici
    public UserHttpObservationController(UserHttpObservationService userHttpObservationService) {
        this.userHttpObservationService = userHttpObservationService;
    }

    // On observe la création d'utilisateur
    @GetMapping("/display/{id}")
    public String triggerDisplay(@PathVariable Long id) {
        // Appelle la méthode de votre service
        userHttpObservationService.displayUser(id);

        return "Consultez votre console pour voir le nom de l'utilisateur " + id;
    }
}
