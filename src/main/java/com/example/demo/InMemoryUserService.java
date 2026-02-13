package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class InMemoryUserService implements UserService{
    public final Map<String, User> users = new HashMap<>();

    @Override
    public User create(User user) {
        users.put(user.id(), user);
        return user;
    }

    @Override
    public User get(String id) {
        return users.get(id);
    }

    @Override
    public Collection<User> getAll() {
        return users.values();
    }
}
