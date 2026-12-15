package ecommerce;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Ecommerce {

    private final Map<String, String> users = new HashMap<>();
    private final List<String> products = List.of("Laptop", "Phone", "Watch");
    private String loggedInUser;
    private String cartItem;

    public boolean register(String email, String password) {
        if (email == null || !email.contains("@") || password == null || password.length() < 6) {
            return false;
        }
        return users.putIfAbsent(email, password) == null;
    }

    public boolean login(String email, String password) {
        if (password != null && password.equals(users.get(email))) {
            loggedInUser = email;
            return true;
        }
        return false;
    }

    public List<String> getProducts() {
        return products;
    }

    public boolean addToCart(String product) {
        if (loggedInUser == null || !products.contains(product)) {
            return false;
        }
        cartItem = product;
        return true;
    }

    public boolean pay(String cardNumber) {
        if (loggedInUser == null || cartItem == null || cardNumber == null || !cardNumber.matches("\\d{16}")) {
            return false;
        }
        cartItem = null;
        return true;
    }

    public boolean logout() {
        if (loggedInUser == null) {
            return false;
        }
        loggedInUser = null;
        cartItem = null;
        return true;
    }
}
