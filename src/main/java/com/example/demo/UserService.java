package com.example.demo;

import java.util.Collection;

public interface UserService {
    User create(User user);
    User getById(String id);
    Collection<User> getAll();
}
