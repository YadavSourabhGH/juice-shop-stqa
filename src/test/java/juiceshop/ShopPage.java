package juiceshop;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Page Object: selectors and browser actions stay here; assertions stay in tests. */
public class ShopPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String baseUrl;
    private final By rows = By.cssSelector("mat-row");
    private final By names = By.cssSelector("app-product .name");
    private boolean welcomeDismissed;

    public ShopPage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.baseUrl = baseUrl;
        wait = new WebDriverWait(driver, Duration.ofSeconds(12));
        wait.ignoring(StaleElementReferenceException.class);
    }

    public void open(String route) {
        driver.get(baseUrl + "/#/" + route);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("navbarAccount")));
        if (!welcomeDismissed) {
            click(By.cssSelector("button[aria-label='Close Welcome Banner']"));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop")));
            welcomeDismissed = true;
        }
        dismissPopup(By.cssSelector(".cc-dismiss"));
    }

    private void dismissPopup(By locator) {
        List<WebElement> buttons = driver.findElements(locator);
        if (!buttons.isEmpty() && buttons.get(0).isDisplayed()) {
            buttons.get(0).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        }
    }

    public void type(By locator, String value) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        input.clear();
        input.sendKeys(value);
    }

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void login(String email, String password) {
        type(By.id("email"), email);
        type(By.id("password"), password);
        click(By.id("loginButton"));
    }

    public boolean loginEnabled() { return driver.findElement(By.id("loginButton")).isEnabled(); }

    public String loginError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error"))).getText();
    }

    public void waitForLogin() {
        wait.until(ExpectedConditions.urlContains("/#/search"));
        wait.until(d -> Boolean.TRUE.equals(((JavascriptExecutor) d)
                .executeScript("return Boolean(localStorage.getItem('token'));")));
    }

    public boolean loggedIn() {
        return Boolean.TRUE.equals(((JavascriptExecutor) driver)
                .executeScript("return Boolean(localStorage.getItem('token'));"));
    }

    public void logout() {
        click(By.id("navbarAccount"));
        click(By.id("navbarLogoutButton"));
        wait.until(d -> !loggedIn());
        click(By.id("navbarAccount"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("navbarLoginButton")));
    }

    public void register(String email) {
        type(By.id("emailControl"), email);
        type(By.id("passwordControl"), ApiClient.PASSWORD);
        type(By.id("repeatPasswordControl"), ApiClient.PASSWORD);
        click(By.cssSelector("mat-select"));
        click(By.cssSelector("mat-option"));
        type(By.id("securityAnswerControl"), "Exam answer");
        click(By.id("registerButton"));
        wait.until(ExpectedConditions.urlContains("/#/login"));
    }

    public void search(String query) {
        List<WebElement> toggle = driver.findElements(By.cssSelector("button[aria-label='Open search']"));
        if (!toggle.isEmpty() && toggle.get(0).isDisplayed()) toggle.get(0).click();
        type(By.cssSelector("#searchQuery input"), query);
        driver.findElement(By.cssSelector("#searchQuery input")).sendKeys(Keys.ENTER);
        if (!query.isEmpty()) {
            wait.until(ExpectedConditions.textToBe(By.id("searchValue"), query));
        }
        wait.until(d -> !d.findElements(By.cssSelector(".emptyState")).isEmpty() ||
                (!d.findElements(names).isEmpty() && d.findElements(names).stream()
                        .anyMatch(name -> name.getText().toLowerCase().contains(query.toLowerCase()))));
    }

    public List<String> productNames() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(names));
        return driver.findElements(names).stream().map(WebElement::getText).toList();
    }

    public boolean noResults() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".emptyState")));
        return driver.findElements(names).isEmpty();
    }

    public void addAppleJuice() {
        search(ApiClient.PRODUCT);
        By card = By.xpath("//app-product[.//div[contains(@class,'name') and normalize-space()='" +
                ApiClient.PRODUCT + "']]");
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(card));
        product.findElement(By.cssSelector("button.btn-basket")).click();
        // Other notifications may still be visible after login.
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("mat-snack-bar-container"), "Placed " + ApiClient.PRODUCT + " into basket"));
        openBasket();
        wait.until(ExpectedConditions.numberOfElementsToBe(rows, 1));
    }

    public void openBasket() {
        open("basket");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("checkoutButton")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("price")));
    }

    public boolean checkoutEnabled() { return driver.findElement(By.id("checkoutButton")).isEnabled(); }
    public int rowCount() { return driver.findElements(rows).size(); }
    public String basketText() { return driver.findElement(By.cssSelector("mat-table")).getText(); }
    public int quantity() {
        return Integer.parseInt(driver.findElement(By.cssSelector("mat-row .mat-column-quantity span.cell-initial-font")).getText().trim());
    }

    public void changeQuantity(boolean increase, int expected) {
        String column = "mat-row .mat-column-quantity button";
        List<WebElement> buttons = driver.findElements(By.cssSelector(column));
        buttons.get(increase ? 1 : 0).click();
        wait.until(d -> quantity() == expected);
    }

    public void removeItem() {
        click(By.cssSelector("mat-row .mat-column-remove button"));
        wait.until(ExpectedConditions.numberOfElementsToBe(rows, 0));
        wait.until(d -> !checkoutEnabled());
    }
}
