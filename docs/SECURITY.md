# Local security exercises

Use the original local Juice Shop instance. These exercises demonstrate weaknesses
intentionally included for learning. They are separate from normal functional tests.

## SQL injection (SEC01)

Run `bash run-tests.sh security`.

The code first checks that a random email and wrong password return 401. It then
submits the email `' OR 1=1--` with a wrong password. In the deliberately vulnerable
login route, the expression changes the SQL query, allowing login. The test checks
that authentication data is returned. It does not print or save the token.

Secure expectation: the application rejects the credentials and returns 401.
Expected learning observation on the unmodified vulnerable app: it returns 200.
A passing demo means the weakness was reproduced. If the demo fails, inspect the
version/configuration before interpreting the result.

Root cause: the login route builds a query using input inside a string. A production
application should use parameterised queries and proper authentication controls.

Source: https://github.com/juice-shop/juice-shop/blob/v20.2.0/routes/login.ts

## XSS (TC29, manual)

In the local website's search box enter:

```html
<iframe src="javascript:alert(`xss`)">
```

Press Enter and observe whether an alert appears. Dismiss the alert and record the
actual result with the local URL and app version. The expected secure behaviour
is to display the input as harmless text without executing JavaScript. No real
user data is read or sent anywhere by this example.

Root cause to investigate: unsafe rendering of user input. In a production app,
use context-appropriate encoding and safe rendering APIs. Do not label the test
as executed until you have actually observed it.

## Result record

SEC01: Not run during preparation.
TC29: Not run during preparation.

These two exercises do not constitute a complete security assessment.
