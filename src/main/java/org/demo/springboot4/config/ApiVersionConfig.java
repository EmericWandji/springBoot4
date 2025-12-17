package org.demo.springboot4.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ApiVersionConfig implements WebMvcConfigurer {

    @Override
    public void configureApiVersioning(ApiVersionConfigurer configurer) {
        // 1. Stratégie Segment de Chemin : /{version}/users/1
        // Le "0" signifie que la version est le tout premier segment après le contexte
        configurer.usePathSegment(0);

        // 2. Stratégie En-tête : X-API-Version: v1.0
        configurer.useRequestHeader("API-Version");

//        // 3. Stratégie Paramètre de requête : /users/1?version=v1.0
//        configurer.useQueryParam("version");
//
//        configurer.setDefaultVersion("v1.0");
//
//        // 4. Type de Média (Content Negotiation) : Accept: application/json;version=v1.0
//        configurer.useMediaTypeParameter(MediaType.valueOf("application/json"), "version");

        // Version par défaut si aucune n'est fournie
        configurer.setDefaultVersion("v1.0");
        // Optionnel : définir les versions supportées et la version par défaut
         configurer.addSupportedVersions("v1.0", "v2.0")
                 .setDefaultVersion("v2.0");
    }
}
