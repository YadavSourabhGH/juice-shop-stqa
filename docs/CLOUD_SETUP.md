# Run without using your Mac's disk space

Use GitHub Codespaces for the live website and GitHub Actions for repeatable test
runs. The large app, browser and build dependencies are installed on GitHub's
machine. You only need a browser on your Mac.

## First cloud setup

1. Put the small testing project in a private GitHub repository.
2. Open the repository, choose Code > Codespaces > Create codespace on main.
3. Choose the smallest available x86_64 machine. Let the environment finish building.
4. The setup installs Java, Maven, Chrome and Docker remotely. It starts the
   original Juice Shop container automatically.
5. Open the Ports tab, find port 3000 and choose Open in Browser. Keep it Private.

This uses a separate copy of the app on the cloud machine. The incomplete local
source installation in app/ is not uploaded or needed.

## Run tests in the Codespaces terminal

```bash
bash cloud-tests.sh
```

For API checks only:

```bash
bash cloud-tests.sh api
```

Chrome runs headlessly on the cloud machine. The app remains available in your
own browser for manual testing and your viva demonstration. Automated browser
tests use a separate browser session, so their clicks are shown in screenshots,
not in the app tab you opened manually.

After a run, open port 8000 from the Ports tab and choose latest.html. Screenshots
are available under target/screenshots in the file explorer. You can download
specific evidence files without downloading the application dependencies.

If the app is stopped, run `bash cloud-start.sh`. To stop only the app, use
`docker stop juice-shop-exam`. The named container keeps its test data in the
cloud workspace until it is removed or the codespace is deleted.

## GitHub Actions

The included workflow runs when the code is pushed. To rerun it, open Actions >
Juice Shop tests > Run workflow. When it finishes, open that run and download
the test-evidence artifact. It contains reports, screenshots and the application
log. The artifact expires after seven days.

Codespaces is for the interactive website. Actions runs are temporary and do not
provide a permanent website link.

## Usage and status

Use your included GitHub allowance and stop the codespace when you finish.
Keep the default small machine; no paid upgrade is needed for this configuration.
If GitHub reports that your included allowance is exhausted, stop rather than
enabling paid usage. Stop/delete unused codespaces through the Codespaces page;
deleting a workspace also removes its unsaved app data.

The cloud files have been prepared locally. Repository creation, a Codespaces
build and live test execution are pending GitHub browser sign-in. No cloud
deployment or successful cloud execution is claimed yet.

References:
- https://docs.github.com/en/codespaces/developing-in-a-codespace/forwarding-ports-in-your-codespace
- https://docs.github.com/en/billing/concepts/product-billing/github-codespaces
