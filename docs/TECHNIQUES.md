# Test design techniques

## Equivalence partitioning

Group inputs expected to behave similarly. Select a representative from each group.

| Feature | Partition | Example | Expected result |
| --- | --- | --- | --- |
| Login | Existing account and correct password | Newly created test user | Login succeeds |
| Login | Unknown account | random email | Error, no session |
| Login | Missing required input | Email only | Login disabled |
| Search | Matching text | Apple Juice | Matching products |
| Search | Unmatched text | exam-no-such-product-928451 | Empty state |
| Registration | Invalid email format | student | Email error |

## Boundary value analysis

In the pinned registration component, password length is 5 to 40 characters,
inclusive. Use 4, 5, 6 and 39, 40, 41 to check both sides of each boundary.

TC19-TC24 cover these values manually. Fill every other required field correctly,
use a unique valid email and set confirmation equal to the password. Move focus
away from the password field to trigger validation. At lengths 4 and 41 the form
must reject the password; at 5, 6, 39 and 40 the length rule must allow it.

Do not confuse the strength-advice widget with the enforced length rule.
The source template also contains a password counter displaying `/20`; the
validator is 5-40. This is a source-review observation to investigate in the UI,
not a defect claimed as reproduced here.

Source: https://github.com/juice-shop/juice-shop/blob/v20.2.0/frontend/src/app/register/register.component.ts

## Login decision table

| Email supplied | Password supplied | Credentials valid | Expected action |
| --- | --- | --- | --- |
| No | No | N/A | Disable Login |
| Yes | No | N/A | Disable Login |
| No | Yes | N/A | Disable Login |
| Yes | Yes | No | Allow submission, then display an error |
| Yes | Yes | Yes | Create session and show products |

The automated suite covers the first, second, fourth and fifth rules. The
password-only rule can be checked during manual testing; it is not counted as
implemented automation in the RTM.

## State transitions

| Starting state | Action | Next state | Check |
| --- | --- | --- | --- |
| Logged out | Valid login | Logged in | Session exists |
| Logged out | Invalid login | Logged out | Error; no session |
| Logged in | Logout | Logged out | Login menu returns |
| Empty basket | Add product | Non-empty basket | One row, quantity one |
| Non-empty basket | Increase quantity | Non-empty basket | Quantity two |
| One item in basket | Remove item | Empty basket | No rows, Checkout disabled |

## Smoke, sanity and regression

Smoke: catalogueLoads and loginAndLogout show that the main app is usable.
Sanity: after a quantity fix, rerun changeQuantity and removeProduct.
Regression: run all 18 normal checks after a change to look for side effects.

## Exploratory charter (10 minutes)

Explore search and basket behaviour after refresh, repeated clicks, case changes
and logout/login. Record the time, inputs, observed behaviour and any follow-up
case. Do not label an unexpected observation as a confirmed defect until you can
reproduce it and describe the expected behaviour.

## White-box coverage

These are black-box browser/API tests. They do not measure statement, branch or
path coverage inside Juice Shop. That requires instrumented source tests. The
RTM describes requirement coverage, which is a different measurement.
