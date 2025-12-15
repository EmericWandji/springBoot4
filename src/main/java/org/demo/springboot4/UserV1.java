package org.demo.springboot4;

public class UserV1{
    Long id;
    String name;

    public UserV1(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "UserV1{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
