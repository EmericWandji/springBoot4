package org.demo.springboot4.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ApiVersionConfig implements WebMvcConfigurer {

    @Override
    public void configureApiVersioning(ApiVersionConfigurer configurer) {

        // Utilise un paramètre de requête nommé "version"
        configurer.useQueryParam("version");

        // Optionnel : définir les versions supportées et la version par défaut
        // configurer.addSupportedVersions("v1", "v2").setDefaultVersion("v1");
    }
}
