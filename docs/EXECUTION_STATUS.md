# Execution status

Preparation date: 11 December 2026

## Cloud preparation

Because the Mac has insufficient free space, the project now includes a
Codespaces dev container, a remote app starter and a headless test runner.
The GitHub Actions workflow also saves application logs and retains evidence
for seven days. Browser authentication is required to create the private
repository and launch the codespace. These cloud operations have not run yet.

The cloud shell scripts passed syntax checks. Temporary mocks checked app
creation/reuse, container ownership, headless mode and propagation of a failed
test command. The final Java sources still compile. These checks do not replace
a live Codespaces build or application test run.

## Startup follow-up

The next user installation attempt ran out of disk space while unpacking the
upstream Cypress desktop binary. Only about 597 MiB was free when checked.
The startup script now skips that unused binary (the exam tests use Selenium)
and checks for at least 3 GiB of available space before installing dependencies.
No personal files or system caches were deleted.

The user successfully downloaded the pinned app from their terminal. That release
does not contain a package-lock.json, so the original unconditional `npm ci`
failed. The startup script now uses `npm install` without a lockfile and `npm ci`
when one exists. It also selects the installed Homebrew Node 25 automatically.
These startup paths, completed-install skipping and failure handling were checked
with temporary command mocks. Live dependency installation is still pending:
the assistant environment cannot resolve registry.npmjs.org. The preparation
results below describe the earlier verification attempt.

## Verified

- All eight Java source files compiled successfully for Java 17.
- Maven resolved the installed Selenium 4.27.0 and TestNG 7.10.2 dependencies.
- Both shell scripts passed Bash syntax checks.
- Runner modes, headless arguments and Maven failure propagation were checked
  using temporary command mocks under macOS Bash 3.2. These were runner checks,
  not application test passes.
- Both Python scripts passed compilation checks.
- Postman JSON and all five embedded script blocks parsed; its local-origin guard was checked.
- The startup script correctly detected the unsupported Node 20 runtime.
- The run script stopped before testing when the local app was unavailable.
- Report generation was checked with temporary fixtures for a successful run,
  a configuration failure with skipped tests and a missing XML result. These
  fixtures were not counted as Juice Shop test results.
- The CSV was checked for 30 unique IDs and matching links to 18 automated methods.
- The seven-page PDF guide was rendered and visually checked.
- An API-suite attempt reached TestNG: the connection setup failed and all six
  API cases were skipped. No application test passed in this attempt.

The Maven preparation command used offline cached dependencies and disabled
repository locks because the environment restricts writes outside this folder:

```bash
mvn -o -Daether.syncContext.named.factory=noop test-compile
```

The normal user command remains `bash run-tests.sh` after starting the app.

## Blocked

The installed Node version is 20.20.2. Juice Shop 20.2.0 declares Node 22-26.
Docker is not installed. Dependency downloads failed due to restricted network
access, and the attempted Java loopback connection returned Operation not permitted.
The real application could not be installed or started during preparation.

## Not verified against the running app

- 12 browser tests and their screenshots.
- 6 API test outcomes; they were skipped after connection setup failed.
- All 30 manual cases.
- Optional SQL injection demo and manual XSS exercise.
- Postman requests and GitHub Actions execution.

Selectors, password boundaries and request paths were checked against the original
v20.2.0 source. That source review is useful preparation, but it does not replace
live execution. The source review references are listed in SOURCES.md.

## Before submission

Install Node 24 LTS or Docker Desktop, start the local app and run the suite.
Update the CSV actual-result fields only after execution. Review the generated
report and investigate any failures. The project is not yet a fully executed
submission and its planned exit criteria have not been met.
