package ecommerce;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Ecommerce {

    private final Map<String, User> users = new HashMap<>();
    private final List<Product> products = List.of(
        new Product("Laptop", 55000.0),
        new Product("Phone", 25000.0),
        new Product("Watch", 3500.0)
    );
    private User loggedInUser;
    private Product cartItem;
    private Payment lastPayment;

    public boolean register(String email, String password) {
        if (email == null || !email.contains("@") || password == null || password.length() < 6) {
            return false;
        }
        return users.putIfAbsent(email, new User(email, password)) == null;
    }

    public boolean login(String email, String password) {
        User user = users.get(email);
        if (user != null && password != null && password.equals(user.getPassword())) {
            loggedInUser = user;
            return true;
        }
        return false;
    }

    public List<String> getProducts() {
        return products.stream().map(Product::getName).toList();
    }

    public List<Product> getProductCatalog() {
        return products;
    }

    public boolean addToCart(String productName) {
        if (loggedInUser == null || productName == null) {
            return false;
        }
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                cartItem = product;
                return true;
            }
        }
        return false;
    }

    public boolean pay(String cardNumber) {
        if (loggedInUser == null || cartItem == null || cardNumber == null || !cardNumber.matches("\\d{16}")) {
            return false;
        }
        lastPayment = new Payment(cardNumber, cartItem.getPrice(), true);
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

    public User getLoggedInUser() {
        return loggedInUser;
    }

    public Product getCartItem() {
        return cartItem;
    }

    public Payment getLastPayment() {
        return lastPayment;
    }
}
