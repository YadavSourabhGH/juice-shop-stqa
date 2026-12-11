package juiceshop;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

@Test(groups = "ui")
public class SearchTest extends BaseUiTest {
    @Test(description = "TC06: Home page displays product names")
    public void catalogueLoads() {
        assertFalse(shop.productNames().isEmpty());
    }

    @Test(description = "TC07: Searching Apple Juice returns matching products")
    public void matchingSearch() {
        shop.search("Apple Juice");
        var names = shop.productNames();
        assertFalse(names.isEmpty());
        for (String name : names) {
            assertTrue(name.toLowerCase().contains("apple juice"));
        }
    }

    @Test(description = "TC08: Unmatched search displays the empty state")
    public void unmatchedSearch() {
        shop.search("exam-no-such-product-928451");
        assertTrue(shop.noResults());
    }
}
