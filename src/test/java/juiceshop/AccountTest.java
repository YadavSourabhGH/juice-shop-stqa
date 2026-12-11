package juiceshop;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

@Test(groups = "ui")
public class AccountTest extends BaseUiTest {
    @Test(description = "TC01: Empty login form keeps Login disabled")
    public void emptyLogin() {
        shop.open("login");
        assertFalse(shop.loginEnabled());
    }

    @Test(description = "TC02: Email without a password keeps Login disabled")
    public void missingPassword() {
        shop.open("login");
        shop.type(By.id("email"), "student@example.test");
        assertFalse(shop.loginEnabled());
    }

    @Test(description = "TC03: Invalid credentials show an error")
    public void invalidLogin() {
        shop.open("login");
        shop.login(ApiClient.newEmail(), "wrong-password");
        assertTrue(shop.loginError().toLowerCase().contains("invalid"));
        assertFalse(shop.loggedIn());
    }

    @Test(description = "TC04: Valid account can log in and log out")
    public void loginAndLogout() throws Exception {
        loginNewUser();
        assertTrue(shop.loggedIn());
        shop.logout();
        assertFalse(shop.loggedIn());
    }

    @Test(description = "TC05: Register through the form, then log in")
    public void registration() {
        String email = ApiClient.newEmail();
        shop.open("register");
        shop.register(email);
        shop.login(email, ApiClient.PASSWORD);
        shop.waitForLogin();
        assertTrue(shop.loggedIn());
    }
}
