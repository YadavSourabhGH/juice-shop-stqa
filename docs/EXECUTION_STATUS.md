# Execution status

## Verified cloud run

Run: 12 December 2026, 00:08:56 IST (11 December 2026, 18:38:56 UTC).
Environment: GitHub Codespaces, original Juice Shop 20.2.0 Docker image.
Command: bash cloud-tests.sh.

All 18 automated tests passed: 12 Selenium browser tests and 6 Java HTTP API
tests. There were no failed or skipped tests and no configuration errors.
The recorded results are in reports/verified-cloud-run.json. The live report
is reports/latest.html; detailed XML and screenshots are under target/.

The execution fixes select HTTP/1.1 for the Java client, wait for the welcome
dialog to close, read the quantity value instead of an icon span, and wait for
the product-specific add confirmation before opening the basket. Search checks
require the requested product among the results because related products can
also match descriptions.

## Remaining scope

The separate manual cases, optional security demo, Postman requests and GitHub
Actions workflow have not been verified in this run. A passing functional
suite is not a security assessment of the intentionally vulnerable app.

## Local limitation

The Mac source installation was blocked by low free disk space. Tests ran on
the cloud machine; no large local application installation was needed.
