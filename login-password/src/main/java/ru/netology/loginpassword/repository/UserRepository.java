package ru.netology.loginpassword.repository;

import org.springframework.stereotype.Repository;
import ru.netology.loginpassword.Authorities;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Repository
public class UserRepository {
    private final Map<String, String> passwords = new HashMap<>();
    private final Map<String, List<Authorities>> authorities = new HashMap<>();

    public UserRepository() {
        passwords.put("user", "pass");
        authorities.put("user", List.of(Authorities.READ, Authorities.WRITE));

        passwords.put("admin", "admin123");
        authorities.put("admin", List.of(Authorities.READ, Authorities.WRITE, Authorities.DELETE));

        passwords.put("guest", "guest");
        authorities.put("guest", List.of());
    }
    public List<Authorities> getUserAuthorities(String user, String password) {
        if (!passwords.containsKey(user)) {
            return List.of();
        }
        String correctPassword = passwords.get(user);
        if (!Objects.equals(password, correctPassword)) {
            return List.of();
        }
        return authorities.get(user);
    }
}
