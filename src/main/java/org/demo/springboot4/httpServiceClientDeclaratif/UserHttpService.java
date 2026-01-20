package org.demo.springboot4.httpServiceClientDeclaratif;

import io.micrometer.observation.annotation.Observed;
import org.demo.springboot4.User;
import org.springframework.stereotype.Service;

@Service
public class UserHttpService {

    private final UserHttpClient userHttpClient;

    public UserHttpService(UserHttpClient userHttpClient) {
        this.userHttpClient = userHttpClient;
    }

    public void displayUser(Long id) {
        // On appelle l'interface, mais c'est le Proxy configuré qui s'exécute
        User user = userHttpClient.getUser(id);
        System.out.println("Nom de l'utilisateur : " + user.name());
    }
}
