# OWASP Juice Shop - STQA exam project

This project tests a local Juice Shop website. It covers account registration,
login, product search and shopping basket operations. The code has 12 browser
tests and 6 API tests. A separate optional demo shows an intentional SQL injection.

The website is the original OWASP application. This submission is the test project
written around it. Target version: **Juice Shop 20.2.0**.

## Cloud option (recommended when your Mac has little free space)

Use GitHub Codespaces to open the live app in your browser. The included
configuration installs the app and tools on GitHub's machine and starts the app
automatically. In the cloud terminal, run `bash cloud-tests.sh` to execute tests.
Open port 3000 for the website and port 8000 for the generated report. Keep the
forwarded ports Private. See `docs/CLOUD_SETUP.md` for the full steps.

GitHub Actions can also run the tests and save downloadable evidence. The cloud suite has been executed successfully: 18 automated tests passed.
See docs/EXECUTION_STATUS.md and reports/verified-cloud-run.json.

## What you need

- Google Chrome.
- Java 17 or newer and Maven 3.9 or newer.
- **Either Docker Desktop, or Node.js 24 LTS with npm and Git.**
- Python 3, used only for the app check and HTML report.
- Internet for the first installation and ChromeDriver download.
- At least 3 GiB of free disk space for the source installation.

On this Mac, Java, Maven, Chrome and Python were found. The default Node is 20.20.2,
but a compatible Homebrew Node 25 installation is also available. The startup
script selects that installation automatically. If a compatible Node cannot be
found, install Node 24 LTS from https://nodejs.org/en/download and reopen Terminal.
Alternatively, install and open Docker Desktop from
https://www.docker.com/products/docker-desktop/.

## Run it on your Mac

1. Open VS Code, choose **File > Open Folder**, and select this project folder.
2. Choose **Terminal > New Terminal**. Run:

   ```bash
   bash start-app.sh
   ```

   The first run downloads the original app and its dependencies. Wait for the
   server to finish starting. Keep this terminal open.

   Release tags without a lockfile use `npm install` on the first run. Once a
   lockfile exists, the installer uses `npm ci` for a repeatable installation.
   The unused Cypress desktop binary is skipped because these tests use Selenium.

3. Open http://127.0.0.1:3000 in Chrome. Confirm that products appear.
4. Open a second VS Code terminal. Run:

   ```bash
   bash run-tests.sh
   ```

5. Open the result:

   ```bash
   open reports/latest.html
   ```

   Chrome opens during UI tests. Screenshots are saved under `target/screenshots`.
   Stop the app with Ctrl+C in the first terminal.

If you are opening Terminal outside VS Code, first run:

```bash
cd /Users/sourabhyadav/Downloads/owasp-juiceshop
```

## Useful commands

| Command | Purpose |
| --- | --- |
| `bash run-tests.sh api` | Run the 6 API tests without opening Chrome |
| `bash run-tests.sh ui` | Run the 12 browser tests |
| `HEADLESS=true bash run-tests.sh` | Run the normal suite with Chrome hidden |
| `bash run-tests.sh security` | Run the separate local SQL injection demo |
| `mvn test-compile` | Compile the code without running tests |

The normal suite does not run the security demo. The API helper uses Java's built-in
HTTP client rather than an additional REST framework. Selenium already supplies
the JSON reader. This keeps the dependency list small.

## Read the code in this order

| File in `src/test/java/juiceshop` | What it does |
| --- | --- |
| `SearchTest.java` | Three short examples of action followed by assertion |
| `AccountTest.java` | Login validation, registration and logout |
| `BasketTest.java` | Add, update and remove products |
| `ShopPage.java` | Finds page elements and performs browser actions |
| `BaseUiTest.java` | Opens Chrome before a test and closes it afterwards |
| `ApiTest.java` | Sends HTTP requests and checks responses |
| `ApiClient.java` | Shares account creation, requests and JSON reading |
| `SecurityDemo.java` | Optional demonstration of a known vulnerability |

Tests do not depend on method order. Browser tests get a new Chrome session for
every method. Tests needing a user create a unique account. The registration test
uses the form; other authenticated tests use the API to prepare their user, then
perform login through the browser. Test accounts remain in the local app until
it is reset. No real email delivery or payment is involved.

## Documentation

- `output/pdf/Exam_Guide.pdf`: a plain, seven-page explanation and viva guide.
- `docs/TEST_PLAN.md`: scope, approach, risks and exit criteria.
- `docs/TEST_CASES.csv`: 30 repeatable manual cases; TC01-TC18 also have automation.
- `docs/RTM.csv`: requirements mapped to test cases and course outcomes.
- `docs/TECHNIQUES.md`: EP, BVA, decision table and state transitions.
- `docs/VIVA.md`: short explanations and questions for the exam.
- `docs/DEFECT_TEMPLATE.md` and `docs/DEFECT_LOG.csv`: record findings after execution.
- `docs/EXECUTION_STATUS.md`: what was actually verified while preparing this project.
- `postman/Juice_Shop.postman_collection.json`: four small API requests.

Open CSV files in Excel, Numbers or VS Code. Every manual test starts as **Not run**.
Do not change that status until you execute it and record the actual result.

## Common problems

| Problem | What to do |
| --- | --- |
| Tests say the app is not ready | Keep the first terminal running; check the browser URL |
| Node 20 is detected | Install Node 24 LTS, reopen Terminal, check `node --version` |
| Docker cannot connect | Open Docker Desktop and wait until its engine is running |
| Port 3000 is already used | Stop the other local server, then start this app |
| `mvn` or `java` not found | Install a JDK and Maven; check `java -version` and `mvn -version` |
| ChromeDriver cannot download | Connect to the internet; Selenium Manager handles the driver |
| Element not found | Use default English and Juice Shop 20.2.0; check the screenshot and log |
| Native dependency fails during npm install | Prefer Docker Desktop, which includes the app's dependencies |
| ENOSPC / no space left on device | Free at least 3 GiB and rerun; the script skips the unused Cypress desktop download |
| Tests fail after editing code | Read `reports/last-run.log`; fix the cause and rerun only that test first |

For one method: `mvn '-Dtest=SearchTest#matchingSearch' test`.
If a matching driver is already installed: `mvn -Dwebdriver.chrome.driver=/absolute/path/to/chromedriver test`.

## Submission scope

This is a focused functional testing project with manual security exercises. Full
checkout, payment, mobile device certification, load testing and source-code coverage
are outside the implemented automation. GitHub Actions is supplied as an optional
CI example; it has not been executed as part of this preparation.

Use only the local app for the security exercises. The Java client accepts local
HTTP origins only. A successful security demo means a known vulnerability was
reproduced, not that the app passed a security assessment.

Source: https://github.com/juice-shop/juice-shop/tree/v20.2.0
Project: https://owasp.org/www-project-juice-shop/
