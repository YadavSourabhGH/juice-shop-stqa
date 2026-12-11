package juiceshop;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

@Test(groups = "ui")
public class BasketTest extends BaseUiTest {
    @Test(description = "TC09: Empty basket keeps Checkout disabled")
    public void emptyBasket() throws Exception {
        loginNewUser();
        shop.openBasket();
        assertEquals(shop.rowCount(), 0);
        assertFalse(shop.checkoutEnabled());
    }

    @Test(description = "TC10: Added product appears with quantity one")
    public void addProduct() throws Exception {
        loginNewUser();
        shop.addAppleJuice();
        assertTrue(shop.basketText().contains(ApiClient.PRODUCT));
        assertEquals(shop.quantity(), 1);
        assertTrue(shop.checkoutEnabled());
    }

    @Test(description = "TC11: Quantity increases to two and decreases to one")
    public void changeQuantity() throws Exception {
        loginNewUser();
        shop.addAppleJuice();
        shop.changeQuantity(true, 2);
        assertEquals(shop.quantity(), 2);
        shop.changeQuantity(false, 1);
        assertEquals(shop.quantity(), 1);
    }

    @Test(description = "TC12: Removing the last product empties the basket")
    public void removeProduct() throws Exception {
        loginNewUser();
        shop.addAppleJuice();
        shop.removeItem();
        assertEquals(shop.rowCount(), 0);
        assertFalse(shop.checkoutEnabled());
    }
}
