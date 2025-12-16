package org.demo.springboot4;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    /* -----------------------------------------------------------------------
    feat: Versioning d'API Natif - Versioning par Header HTTP/Query parameter
     ------------------------------------------------------------------------*/
    //Version v1.0
    @GetMapping(value = "/{id}", version="v1.0")
    public UserV1 getUserV1(@PathVariable Long id) {
        return new UserV1(id, "Emeric Wandji");
    }

    //Version v2.0
    @GetMapping(value = "/{id}", version="v2.0")
    public UserV2 getUserV2(@PathVariable Long id) {
        return new UserV2(id, "Emeric Wandji", "emericwandji@mail.com");
    }

    /* ------------------------------------------------------------------
    feat: Versioning d'API Natif - Versioning par Path Segment
     --------------------------------------------------------------------*/
    //Version v1.0
    @GetMapping(value = "/{version}/{id}", version="v1.0")
    public UserV1 getUserV1PathSegment(@PathVariable Long id) {
        return new UserV1(id, "Emeric Wandji");
    }

    //Version v2.0
    @GetMapping(value = "/{version}/{id}", version="v2.0")
    public UserV2 getUserV2PathSegment(@PathVariable Long id) {
        return new UserV2(id, "Emeric Wandji", "emericwandji@mail.com");
    }


    /* -----------------------------------------------------------------------------
    feat: Versioning d'API Natif - Versioning par Media type (Content-Type ou Accept)
     ------------------------------------------------------------------------------*/
    // Spring cherchera un en-tête Accept contenant le paramètre 'version=v1.0'
    @GetMapping(value = "/{id}", version="v1.0", produces = "application/json")
    public UserV1 getUserV1MediaType(@PathVariable Long id) {
        return new UserV1(id, "John");
    }

    // Spring cherchera un en-tête Accept contenant le paramètre 'version=v2.0'
    @GetMapping(value = "/{id}", version="v2.0", produces = "application/json")
    public UserV2 getUserV2MediaType(@PathVariable Long id) {
        return new UserV2(id, "John", "john@mail.com");
    }

}
