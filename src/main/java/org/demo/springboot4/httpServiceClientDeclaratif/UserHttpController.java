package org.demo.springboot4.httpServiceClientDeclaratif;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserHttpController {

    private final UserHttpService userHttpService;

    // Spring injecte automatiquement le UserService ici
    public UserHttpController(UserHttpService userHttpService) {
        this.userHttpService = userHttpService;
    }

    @GetMapping("/display/{id}")
    public String triggerDisplay(@PathVariable Long id) {
        // Appelle la méthode de votre service
        userHttpService.displayUser(id);

        return "Consultez votre console pour voir le nom de l'utilisateur " + id;
    }
}
