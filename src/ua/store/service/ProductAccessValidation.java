package ua.store.service;

import ua.store.model.Product;
import ua.store.model.User;

import java.util.Optional;

public class ProductAccessValidation {

    public enum Permission {
        READ,
        CREATE,
        UPDATE,
        DELETE
    }

    private static volatile ProductAccessValidation instance;

    private ProductAccessValidation() {
    }

    public static ProductAccessValidation getInstance() {
        if (instance == null) {
            synchronized (ProductAccessValidation.class) {
                if (instance == null) {
                    instance = new ProductAccessValidation();
                }
            }
        }
        return instance;
    }

    public boolean hasPermission(User user, Permission permission) {
        if (user == null) {
            return false;
        }

        return switch (permission) {
            case READ -> true;
            case CREATE, UPDATE, DELETE -> hasElevatedAccess(user);
        };
    }

    public boolean canReadProduct(User user, Product product) {
        return hasPermission(user, Permission.READ);
    }

    public boolean canCreateProduct(User user) {
        return hasPermission(user, Permission.CREATE);
    }

    public boolean canUpdateProduct(User user, Product product) {
        if (!hasPermission(user, Permission.UPDATE)) {
            return false;
        }
        return isOwnerOrAdmin(user, product);
    }

    public boolean canDeleteProduct(User user, Product product) {
        if (!hasPermission(user, Permission.DELETE)) {
            return false;
        }
        return isOwnerOrAdmin(user, product);
    }

    public Optional<String> getAccessDeniedReason(User user, Permission permission) {
        if (user == null) {
            return Optional.of("Користувач не автентифікований");
        }

        return switch (permission) {
            case READ -> Optional.empty();
            case CREATE -> hasElevatedAccess(user)
                ? Optional.empty()
                : Optional.of("Недостатньо прав для створення товару");
            case UPDATE -> !hasElevatedAccess(user)
                ? Optional.of("Недостатньо прав для оновлення товару")
                : (!isOwnerOrAdmin(user, null)
                    ? Optional.of("Ви не маєте права оновлювати цей товар")
                    : Optional.empty());
            case DELETE -> !hasElevatedAccess(user)
                ? Optional.of("Недостатньо прав для видалення товару")
                : (!isOwnerOrAdmin(user, null)
                    ? Optional.of("Ви не маєте права видаляти цей товар")
                    : Optional.empty());
        };
    }

    private boolean hasElevatedAccess(User user) {
        String email = user.getEmail();
        if (email != null && (email.contains("admin") || email.contains("manager"))) {
            return true;
        }
        String login = user.getLogin();
        if (login != null && (login.toLowerCase().contains("admin") || login.toLowerCase().contains("manager"))) {
            return true;
        }
        return false;
    }

    private boolean isOwnerOrAdmin(User user, Product product) {
        if (product == null) {
            return hasElevatedAccess(user);
        }
        return hasElevatedAccess(user);
    }
}
