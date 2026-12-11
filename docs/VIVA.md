# Viva notes

## A short introduction

"My project tests the OWASP Juice Shop website. I selected registration, login,
search and basket features. I wrote manual test cases and automated 18 checks
using Java, Selenium and TestNG. I also added API checks using Java's HTTP client.
The tests produce a report so I can explain which cases passed or failed."

Use the actual run status when presenting. Until the app has been installed and
the suite executed, say the code is compiled but live verification is pending.

## How it works

Maven reads pom.xml and loads Selenium and TestNG. TestNG finds methods marked
with @Test. For a browser test, @BeforeMethod checks the app, starts Chrome and
opens the page. The test asks ShopPage to perform an action. An assertion compares
the result with the expected outcome. @AfterMethod saves a screenshot and closes
Chrome. The Python report script reads TestNG's XML results.

For API tests, Java sends requests directly to the app. It checks HTTP status and
the response data without opening a browser.

## Explain one test

Read matchingSearch in SearchTest.java:

1. shop.search("Apple Juice") enters text and presses Enter.
2. shop.productNames() reads the displayed product names.
3. assertFalse(names.isEmpty()) checks that results exist.
4. A for loop checks that every displayed name contains the query.

If either condition is false, TestNG fails the test. The wait in ShopPage lets
the updated results arrive before the assertions run.

## Common questions

**What is Selenium?** A library that controls a real browser: open pages, enter
text, click buttons and read elements.

**What is TestNG?** A test runner. It organises tests, runs setup/cleanup methods,
evaluates assertions and produces results.

**What is Maven?** The build tool. It downloads dependencies, compiles Java and
runs tests. pom.xml lists the dependencies and plugin versions.

**What is Page Object Model?** Keep page actions and selectors in a separate
class. Here ShopPage contains them. Test classes describe behaviour and assertions.
For this small project, one Page Object is enough.

**What is an assertion?** A condition that must be true for the test to pass.
For example, quantity should equal 2 after one increase from 1.

**What is an explicit wait?** Wait for a specific condition, such as an element
becoming clickable. It is more useful than pausing for a fixed number of seconds.

**Why create a new account?** It gives the test an empty basket and removes test
order dependence. UUID creates a unique email. example.test is test data.

**Why use the API during UI setup?** It prepares a user quickly. Registration
itself is still tested separately through the browser form.

**What do HTTP 200, 201 and 401 mean?** 200 means success, 201 means a resource was
created, and 401 means authentication is missing or invalid.

**Functional vs non-functional testing?** Functional checks ask whether a feature
works. Non-functional checks examine qualities such as performance and security.
This implementation focuses on functional behaviour with a separate security demo.

**Verification vs validation?** Verification checks work products against their
specification, such as reviewing test cases. Validation checks whether the running
software satisfies the intended use.

**What is an RTM?** A requirements traceability matrix. It links each requirement
to its test cases and shows what has been covered.

**What is a defect lifecycle?** New, triaged, assigned, fixed, retested and closed.
If retesting fails, reopen it. A setup problem should first be investigated as an
environment issue rather than automatically logged as a website defect.

**What is defect clustering?** Many defects may concentrate in a few components.
Use observed history to focus testing; this project has no measured defect history.

**What is the pesticide paradox?** Repeating the same cases eventually misses new
problems. Add varied data and exploratory tests as the app changes.

**Does a passing security demo mean the website is secure?** No. Here it means
the intentional vulnerability was reproduced. Keep that result separate.

**What is not covered?** Full purchase/payment, load testing, all security
challenges, real mobile devices and instrumented code coverage.

**What is CI?** Running checks automatically after a code change. The supplied
GitHub Actions example starts a local container, runs the suite and saves reports.
It is an optional configuration and has not yet been executed.

## Five-minute demonstration

1. Start Juice Shop before the viva; show the local product page.
2. Show TEST_CASES.csv and explain one positive and one negative case.
3. Run `bash run-tests.sh api` and explain status codes.
4. Run `mvn '-Dtest=SearchTest#matchingSearch' test` with Chrome visible.
5. Show ShopPage.search and the assertions in matchingSearch.
6. If a full run has already been completed, show its real report and screenshots.
7. Explain the limitations honestly. Do the optional security demo only if asked.
