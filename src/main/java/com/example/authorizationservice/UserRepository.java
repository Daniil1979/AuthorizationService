package com.example.authorizationservice;

import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class UserRepository {

    // Пример "базы данных"
    private static final Map<String, String> USER_CREDENTIALS = new HashMap<>();
    private static final Map<String, List<Authorities>> USER_AUTHORITIES = new HashMap<>();

    static {
        USER_CREDENTIALS.put("admin", "123");
        USER_CREDENTIALS.put("user", "pass");

        USER_AUTHORITIES.put("admin", Arrays.asList(Authorities.READ, Authorities.WRITE, Authorities.DELETE));
        USER_AUTHORITIES.put("user", Arrays.asList(Authorities.READ));
    }

    public List<Authorities> getUserAuthorities(String user, String password) {
        String storedPassword = USER_CREDENTIALS.get(user);
        if (storedPassword != null && storedPassword.equals(password)) {
            return USER_AUTHORITIES.get(user);
        }
        return Collections.emptyList();
    }
}