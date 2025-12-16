package org.demo.springboot4.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ApiVersionConfig implements WebMvcConfigurer {

    @Override
    public void configureApiVersioning(ApiVersionConfigurer configurer) {

        // Indique à Spring de chercher un paramètre nommé "version"
        // dans le Content-Type "application/json"
        configurer.useMediaTypeParameter(MediaType.valueOf("application/json"), "version");

        // Optionnel : définir les versions supportées et la version par défaut
         configurer.addSupportedVersions("v1.0", "v2.0")
                 .setDefaultVersion("v2.0");
    }
}
