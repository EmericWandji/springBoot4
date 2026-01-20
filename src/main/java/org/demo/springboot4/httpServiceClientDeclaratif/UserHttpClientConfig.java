package org.demo.springboot4.httpServiceClientDeclaratif;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class UserHttpClientConfig {

    @Bean
    public UserHttpClient userClient() {

        RestClient restClient = RestClient.builder()
                .baseUrl("http://localhost:8080")
                .build();

        // Fait le pont entre les annotations @GetExchange de l'interface et le moteur RestClient.
        RestClientAdapter adapter = RestClientAdapter.create(restClient);

        // Fabrication dynamiquement de l'implémentation concrète de l'interface UserClient.
        // C'est cet objet (le Bean) qui sera réellement injecté dans nos services pour passer les appels HTTP.
        return HttpServiceProxyFactory
                .builderFor(adapter)
                .build()
                .createClient(UserHttpClient.class);
    }
}
