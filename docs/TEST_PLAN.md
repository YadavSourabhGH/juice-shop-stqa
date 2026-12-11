# Test plan

Project: OWASP Juice Shop testing
Student: Sourabh Yadav
Course: Software Testing and Quality Assurance, Semester V
Application: original OWASP Juice Shop 20.2.0 on a local computer

## Objective

Check whether a user can register, log in, search products and maintain a basket.
Document invalid inputs as well as successful flows. Use automation to repeat
these checks and keep evidence of the results.

## Scope

Automated: registration, login, logout, product list, matching/unmatched search,
empty basket, add product, quantity changes, remove product, six API checks.
Manual: password boundaries, invalid registration data, search variations, basket
lower boundary, narrow viewport, exploratory testing, local SQL injection and XSS.

Not implemented: full purchase, real payments, sustained load tests, real mobile
devices, accessibility audit, email verification, OAuth, complete OWASP coverage,
and instrumentation of the original application's unit-test coverage.

## Requirements and test environment

Use the default English interface, unchanged seed products and an isolated local
instance. Use Chrome for browser automation, Java 17+, Maven, and Juice Shop 20.2.0.
Docker is the preferred app setup; Node 24 LTS is the source-install alternative.
The test runner is sequential. There are no real customer accounts or payments.

## Test process

1. Read the features and identify requirements R01-R09 in the RTM.
2. Design normal, invalid and boundary cases before execution.
3. Start the app and check that products load.
4. Execute manual cases and record actual results, date and evidence path.
5. Run the API group, then the browser group. Review failures before rerunning.
6. Report confirmed findings using the defect template. Keep setup failures separate.
7. Rerun affected tests after a change, then run the normal regression suite.
8. Summarise results, unresolved risks and unmet exit criteria.

## Entry criteria

- Local app responds with a product list and is reachable in Chrome.
- Correct runtime and dependencies are installed.
- Test data is disposable and the app uses the pinned version.
- Expected outcomes and test steps have been reviewed.

## Exit criteria

- All 18 normal automated tests have run, with no unexplained failures or skips.
- The selected manual cases have actual results and evidence.
- Any functional failures have been investigated and documented.
- Intentional security weaknesses are identified separately from functional results.
- The run report and remaining limitations are included with the submission.

These are planned criteria. They were not met during preparation because the live
application could not be installed in the restricted environment. See execution status.

## Priority and risks

High: account access and basket correctness. Medium: search variations and validation.
Lower: appearance at one narrow viewport. Login failure blocks authenticated tests,
so investigate it before treating later basket failures as separate application bugs.

Version changes may alter selectors. Pinning the app reduces that risk. A new
account for each authenticated test prevents leftovers in an earlier basket from
changing another test's result. Source installations retain data; Docker without
a volume discards it after the container stops.

## Tools and responsibilities

The student runs the cases, records evidence and explains findings. Selenium
controls Chrome. TestNG starts the tests and evaluates assertions. Java HttpClient
calls the API. Maven manages dependencies and test execution. Python converts real
TestNG output to a readable report. Postman provides a small manual API demonstration.

## Course mapping

| CO | Evidence in this submission |
| --- | --- |
| CO1 | Test plan, entry/exit criteria, RTM, defect lifecycle explanation |
| CO2 | Manual cases, EP, BVA, decision table and state transitions |
| CO3 | Selenium, Page Object Model, TestNG, API checks and result reporting |
| CO4 | Risk priorities, exploratory charter and local OWASP exercises |
| CO5 | A reusable test project and optional GitHub Actions workflow |

This is selected coverage of the syllabus. It does not claim implementation of
every named tool, a performance benchmark or full branch/path coverage.

## Closure template

Run date: [fill after execution]
Environment and app version: [record]
Automated pass / fail / skip counts: [copy from the real report]
Manual pass / fail / not-run counts: [calculate from the updated CSV]
Open defects and known intentional weaknesses: [list IDs]
Exit criteria met: [yes/no, with reason]
Remaining work: [record]
