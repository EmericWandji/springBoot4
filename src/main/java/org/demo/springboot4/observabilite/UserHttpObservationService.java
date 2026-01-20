package org.demo.springboot4.observabilite;

import io.micrometer.observation.annotation.Observed;
import org.demo.springboot4.User;
import org.demo.springboot4.httpServiceClientDeclaratif.UserHttpClient;
import org.springframework.stereotype.Service;

@Service
public class UserHttpObservationService {

    private final UserHttpClient userHttpClient;

    public UserHttpObservationService(UserHttpClient userHttpClient) {
        this.userHttpClient = userHttpClient;
    }

    @Observed(name = "user.display", contextualName = "create-new-user-process")
    public void displayUser(Long id) {
        User user = userHttpClient.getUser(id);
        System.out.println("Nom de l'utilisateur : " + user.name());
    }
}
