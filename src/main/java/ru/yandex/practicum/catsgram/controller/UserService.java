package ru.yandex.practicum.catsgram.controller;

import org.springframework.stereotype.Service;
import ru.yandex.practicum.catsgram.model.User;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {
    private Map<Long, User> users = new HashMap<>();
    private long nextId = 1L; // Начальный идентификатор

    public void addUser(User user) {
        user.setId(getNextId());
        user.setRegistrationDate(LocalDate.now().atStartOfDay().toInstant(ZoneOffset.UTC));

        users.put(user.getId(), user);
    }

    private synchronized long getNextId() {
        return nextId++;
    }

    public User getUser(Long id) {
        return users.get(id);
    }

    public void updateEmail(long id, String email) {
        User user = users.get(id);
        if (user != null) {
            user.setEmail(email);
        }
    }

    public void updatePassword(long id, String password) {
        User user = users.get(id);
        if (user != null) {
            user.setPassword(password);
        }
    }

    public void updateUsername(long id, String username) {
        User user = users.get(id);
        if (user != null) {
            user.setUsername(username);
        }
    }

    public boolean isEmailAlreadyUsed(String email) {
        for (User user : users.values()) {
            if (email.equals(user.getEmail())) {
                return true;
            }
        }
        return false;
    }
}
