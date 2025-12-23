package org.demo.springboot4;

public record User(Long id, String name, String email) {
    // Grâce à @NullMarked, aucun champ ne peut être null à la création
}
