# Sources and version notes

The application under test is OWASP Juice Shop, maintained by its original authors.
This submission adds an independent testing project and does not copy the app.

- Official project: https://owasp.org/www-project-juice-shop/
- Pinned source: https://github.com/juice-shop/juice-shop/tree/v20.2.0
- Runtime requirements: https://github.com/juice-shop/juice-shop/blob/v20.2.0/package.json
- Login form: https://github.com/juice-shop/juice-shop/blob/v20.2.0/frontend/src/app/login/login.component.html
- Login session handling: https://github.com/juice-shop/juice-shop/blob/v20.2.0/frontend/src/app/login/login.component.ts
- Registration validators: https://github.com/juice-shop/juice-shop/blob/v20.2.0/frontend/src/app/register/register.component.ts
- Registration form: https://github.com/juice-shop/juice-shop/blob/v20.2.0/frontend/src/app/register/register.component.html
- Search input: https://github.com/juice-shop/juice-shop/blob/v20.2.0/frontend/src/app/mat-search-bar/mat-search-bar.component.html
- Search results: https://github.com/juice-shop/juice-shop/blob/v20.2.0/frontend/src/app/search-result/search-result.component.html
- Product card: https://github.com/juice-shop/juice-shop/blob/v20.2.0/frontend/src/app/product/product.component.html
- Basket controls: https://github.com/juice-shop/juice-shop/blob/v20.2.0/frontend/src/app/purchase-basket/purchase-basket.component.html
- Basket updates: https://github.com/juice-shop/juice-shop/blob/v20.2.0/frontend/src/app/purchase-basket/purchase-basket.component.ts
- API authentication: https://github.com/juice-shop/juice-shop/blob/v20.2.0/frontend/src/app/Services/user.service.ts
- Vulnerable login implementation: https://github.com/juice-shop/juice-shop/blob/v20.2.0/routes/login.ts
- Selenium documentation: https://www.selenium.dev/documentation/webdriver/
- TestNG documentation: https://testng.org/
- Java HttpClient: https://docs.oracle.com/en/java/javase/17/docs/api/java.net.http/java/net/http/HttpClient.html

Source files were inspected on 11 December 2026. Browser selectors and expected
behaviour are based on this pinned version. Live confirmation remains pending.
