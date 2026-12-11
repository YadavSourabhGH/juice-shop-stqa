package juiceshop;

import java.util.Map;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static juiceshop.ApiClient.*;
import static org.testng.Assert.*;

@Test(groups = "api")
public class ApiTest {
    private ApiClient api;

    @BeforeClass(alwaysRun = true)
    public void connect() throws Exception {
        api = new ApiClient();
        api.checkServer();
    }

    @Test(description = "TC13: Product API returns successful structured data")
    public void productList() throws Exception {
        var response = api.get("/rest/products/search?q=");
        expectStatus(response, 200);
        assertTrue(response.headers().firstValue("Content-Type").orElse("").contains("application/json"));
        assertFalse(list(api.object(response).get("data")).isEmpty());
    }

    @Test(description = "TC14: API search returns the requested product")
    public void productSearch() throws Exception {
        var response = api.get("/rest/products/search?q=" + encode(PRODUCT));
        expectStatus(response, 200);
        var products = list(api.object(response).get("data"));
        assertFalse(products.isEmpty());
        assertTrue(products.stream().anyMatch(product -> PRODUCT.equals(product.get("name"))));
    }

    @Test(description = "TC15: Unmatched API search returns an empty array")
    public void noMatches() throws Exception {
        var response = api.get("/rest/products/search?q=exam-no-such-product-928451");
        expectStatus(response, 200);
        assertTrue(list(api.object(response).get("data")).isEmpty());
    }

    @Test(description = "TC16: New API account receives a token and its own basket")
    public void registerAndLogin() throws Exception {
        var account = api.createAccount();
        assertNotNull(account.token());
        assertFalse(account.token().isBlank());
        assertTrue(account.basketId() > 0);
        var response = api.request("GET", "/rest/basket/" + account.basketId(), null, account.token());
        expectStatus(response, 200);
        assertTrue(list(map(api.object(response).get("data")).get("Products")).isEmpty());
    }

    @Test(description = "TC17: Invalid API credentials return 401")
    public void invalidCredentials() throws Exception {
        expectStatus(api.login(newEmail(), "wrong-password"), 401);
    }

    @Test(description = "TC18: Basket modification without a token is rejected")
    public void unauthenticatedBasket() throws Exception {
        var response = api.request("POST", "/api/BasketItems/",
                Map.of("ProductId", api.productId(), "BasketId", 1, "quantity", 1), null);
        expectStatus(response, 401);
    }
}
