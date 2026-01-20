package org.demo.springboot4.httpServiceClientDeclaratif;

import org.demo.springboot4.User;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange(url = "/user")
public interface UserHttpClient {

    @GetExchange("/{id}")
    User getUser(@PathVariable Long id);

    @PostExchange
    User createUser(@RequestBody UserRequest request);

    @DeleteExchange("/{id}")
    String deleteUser(@PathVariable Long id);
}
