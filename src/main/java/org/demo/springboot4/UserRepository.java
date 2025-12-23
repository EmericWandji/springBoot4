package org.demo.springboot4;


public interface UserRepository {
    User findByEmail(String email);
    User findById(long id);
}
