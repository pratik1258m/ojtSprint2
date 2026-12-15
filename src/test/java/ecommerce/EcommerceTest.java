package ecommerce;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class EcommerceTest {
     Ecommerce app;

    @BeforeMethod
    public void setUp() {
        app = new Ecommerce();
    }
    @AfterMethod
    public void tearDown() {
        app = null;
    }
    @Test
    public void testRegistration() {
        Assert.assertTrue(app.register("user@shop.com", "Pass123"));
        Assert.assertFalse(app.register("user@shop.com", "Pass123"));
    }
    @Test
    public void testLogin() {
        app.register("user@shop.com", "Pass123");
        Assert.assertTrue(app.login("user@shop.com", "Pass123"));
        Assert.assertEquals(app.getLoggedInUser().getEmail(), "user@shop.com");
        Assert.assertFalse(app.login("user@shop.com", "Wrong"));
    }
    @Test
    public void testProducts() {
        app.register("user@shop.com", "Pass123");
        app.login("user@shop.com", "Pass123");
        Assert.assertTrue(app.getProducts().contains("Laptop"));
        Assert.assertTrue(app.addToCart("Phone"));
        Assert.assertEquals(app.getCartItem().getName(), "Phone");
        Assert.assertEquals(app.getCartItem().getPrice(), 25000.0);
    }
    @Test
    public void testLogout() {
        app.register("user@shop.com", "Pass123");
        app.login("user@shop.com", "Pass123");
        Assert.assertTrue(app.logout());
        Assert.assertFalse(app.logout());
    }
}
