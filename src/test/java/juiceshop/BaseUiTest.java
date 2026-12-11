package juiceshop;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseUiTest {
    protected WebDriver driver;
    protected ShopPage shop;
    protected ApiClient api;

    @BeforeMethod(alwaysRun = true)
    public void openBrowser() throws Exception {
        api = new ApiClient();
        api.checkServer();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000", "--lang=en-US", "--disable-dev-shm-usage");
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        shop = new ShopPage(driver, api.baseUrl());
        shop.open("search");
    }

    protected void loginNewUser() throws Exception {
        var account = api.createAccount();
        shop.open("login");
        shop.login(account.email(), ApiClient.PASSWORD);
        shop.waitForLogin();
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult result) throws Exception {
        if (driver == null) return;
        try {
            // Keep a real screenshot of every UI test for the viva.
            Path folder = Path.of("target", "screenshots");
            Files.createDirectories(folder);
            String name = result.getMethod().getMethodName() + "-" + result.getStatus() + ".png";
            Files.write(folder.resolve(name), ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
        } finally {
            driver.quit();
            driver = null;
        }
    }
}
