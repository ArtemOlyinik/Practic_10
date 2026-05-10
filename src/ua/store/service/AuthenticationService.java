package ua.store.service;

import ua.store.model.User;
import ua.store.validation.UserValidationService;
import ua.store.validation.ValidationResult;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class AuthenticationService {

    public enum Role {
        ADMIN,
        MANAGER,
        CUSTOMER
    }

    private final Map<String, User> users;
    private final Map<String, String> sessions;
    private final UserValidationService validationService;

    private static volatile AuthenticationService instance;

    private AuthenticationService() {
        this.users = new HashMap<>();
        this.sessions = new HashMap<>();
        this.validationService = new UserValidationService();
    }

    public static AuthenticationService getInstance() {
        if (instance == null) {
            synchronized (AuthenticationService.class) {
                if (instance == null) {
                    instance = new AuthenticationService();
                }
            }
        }
        return instance;
    }

    public ValidationResult register(String login, String email, String password, String phone) {
        ValidationResult result = validationService.validate(
                User.builder().login(login).email(email).password(password).phone(phone).build()
        );

        if (!result.hasErrors()) {
            if (users.containsKey(login)) {
                result.addMessage("Користувач з таким логіном вже існує");
                return result;
            }

            User user = User.builder()
                    .login(login)
                    .email(email)
                    .password(password)
                    .phone(phone)
                    .build();
            users.put(login, user);
        }

        return result;
    }

    public Optional<String> login(String login, String password) {
        User user = users.get(login);
        if (user != null && user.getPassword().equals(password)) {
            String sessionId = generateSessionId();
            sessions.put(sessionId, login);
            return Optional.of(sessionId);
        }
        return Optional.empty();
    }

    public void logout(String sessionId) {
        sessions.remove(sessionId);
    }

    public Optional<User> getUserBySession(String sessionId) {
        String login = sessions.get(sessionId);
        if (login != null) {
            return Optional.ofNullable(users.get(login));
        }
        return Optional.empty();
    }

    public boolean isLoggedIn(String sessionId) {
        return sessions.containsKey(sessionId);
    }

    public ValidationResult validateCredentials(String login, String password) {
        ValidationResult result = new ValidationResult();
        if (login == null || login.isEmpty()) {
            result.addMessage("Логін не може бути порожнім");
        }
        if (password == null || password.isEmpty()) {
            result.addMessage("Пароль не може бути порожнім");
        }
        return result;
    }

    private String generateSessionId() {
        return "session_" + System.currentTimeMillis() + "_" + (int)(Math.random() * 10000);
    }

    public int getUserCount() {
        return users.size();
    }

    public int getActiveSessionCount() {
        return sessions.size();
    }
}
