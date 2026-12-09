package murach;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import murach.business.Cart;
import murach.business.LineItem;
import murach.business.Product;
import murach.business.User;
import murach.data.ProductIO;
import murach.data.UserIO;
import murach.util.CookieUtil;

class AppModelsTest {

    @Test
    void testCookieUtilFindsMatchingCookie() {
        Cookie[] cookies = new Cookie[] {
            new Cookie("JSESSIONID", "ABC123"),
            new Cookie("userEmail", "jsmith@gmail.com")
        };
        assertEquals("jsmith@gmail.com", CookieUtil.getCookieValue(cookies, "userEmail"));
        assertEquals("", CookieUtil.getCookieValue(cookies, "missingCookie"));
        assertEquals("", CookieUtil.getCookieValue(null, "userEmail"));
    }

    @Test
    void testProductIOGetProductsAndGetProduct(@TempDir Path tempDir) throws Exception {
        Path productsFile = tempDir.resolve("products.txt");
        Files.writeString(productsFile,
                "8601|86 (the band) - True Life Songs and Pictures|14.95\n" +
                "pf01|Paddlefoot - The First CD|12.95\n");

        ArrayList<Product> products = ProductIO.getProducts(productsFile.toString());
        assertEquals(2, products.size());
        assertEquals("8601", products.get(0).getCode());
        assertEquals("$14.95", products.get(0).getPriceCurrencyFormat());

        Product pf01 = ProductIO.getProduct("pf01", productsFile.toString());
        assertNotNull(pf01);
        assertEquals("Paddlefoot - The First CD", pf01.getDescription());
        assertEquals(12.95, pf01.getPrice(), 0.001);
        assertNull(ProductIO.getProduct("unknown", productsFile.toString()));
    }

    @Test
    void testUserIOAddAndRead(@TempDir Path tempDir) {
        Path emailFile = tempDir.resolve("EmailList.txt");
        User u1 = new User("John", "Smith", "jsmith@gmail.com");
        User u2 = new User("Joel", "Murach", "joelmurach@yahoo.com");

        assertTrue(UserIO.add(u1, emailFile.toString()));
        assertTrue(UserIO.add(u2, emailFile.toString()));

        ArrayList<User> users = UserIO.getUsers(emailFile.toString());
        assertEquals(2, users.size());
        assertEquals("jsmith@gmail.com", users.get(0).getEmail());
        assertEquals("joelmurach@yahoo.com", users.get(1).getEmail());

        User found = UserIO.getUser("jsmith@gmail.com", emailFile.toString());
        assertNotNull(found);
        assertEquals("John", found.getFirstName());
        assertEquals("Smith", found.getLastName());
    }

    @Test
    void testCartAddUpdateAndRemove() {
        Cart cart = new Cart();
        Product p1 = new Product("8601", "86 (the band)", 14.95);
        Product p2 = new Product("pf01", "Paddlefoot 1", 12.95);

        cart.addItem(new LineItem(p1, 2));
        cart.addItem(new LineItem(p2, 1));
        assertEquals(2, cart.getCount());
        assertEquals(42.85, cart.getTotal(), 0.001);

        // Update quantity
        cart.addItem(new LineItem(p1, 3));
        assertEquals(2, cart.getCount());
        assertEquals(57.80, cart.getTotal(), 0.001);

        // Remove item
        cart.removeItem(new LineItem(p1, 0));
        assertEquals(1, cart.getCount());
        assertEquals("$12.95", cart.getTotalCurrencyFormat());
    }
}
