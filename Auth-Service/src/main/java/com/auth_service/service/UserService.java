package com.auth_service.service;

import com.auth_service.model.User;
import org.springframework.stereotype.Service;


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


@Service
public class UserService {


// simple in-memory store: username -> User
private final Map<String, User> users = new ConcurrentHashMap<>();


public boolean register(String username, String password) {
if (users.containsKey(username)) return false;
// NOTE: store hashed password in production
users.put(username, new User(username, password));
return true;
}


public User findByUsername(String username) {
return users.get(username);
}


public boolean validate(String username, String password) {
User u = users.get(username);
if (u == null) return false;
return u.getPassword().equals(password);
}
}