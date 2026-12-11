#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

# Docker already includes the right Node version and the app dependencies.
if command -v docker >/dev/null 2>&1; then
  if ! docker info >/dev/null 2>&1; then
    echo "Open Docker Desktop, wait until it is ready, then run this command again."
    exit 2
  fi
  echo "Starting Juice Shop 20.2.0 at http://127.0.0.1:3000"
  echo "Press Ctrl+C to stop. This container's data is removed when it stops."
  exec docker run --rm -p 127.0.0.1:3000:3000 bkimminich/juice-shop:v20.2.0
fi

echo "Docker is not installed; using the source installation."
# Prefer an installed compatible Homebrew Node when the default Node is too old.
node_major=0
if command -v node >/dev/null 2>&1; then
  node_major=$(node -p 'Number(process.versions.node.split(".")[0])')
fi
if (( node_major < 22 || node_major > 26 )); then
  for node_bin in /opt/homebrew/opt/node@24/bin /opt/homebrew/opt/node@22/bin /opt/homebrew/opt/node@25/bin /opt/homebrew/opt/node@26/bin; do
    if [[ -x "$node_bin/node" && -x "$node_bin/npm" ]]; then
      export PATH="$node_bin:$PATH"
      echo "Using installed Node $(node --version)"
      break
    fi
  done
fi
if ! command -v node >/dev/null 2>&1 || ! command -v npm >/dev/null 2>&1; then
  echo "Install Node.js 24 LTS from https://nodejs.org, or install Docker Desktop."
  exit 2
fi
node_major=$(node -p 'Number(process.versions.node.split(".")[0])')
if (( node_major < 22 || node_major > 26 )); then
  echo "Juice Shop 20.2.0 needs Node 22-26. Found: $(node --version)"
  echo "Install Node.js 24 LTS from https://nodejs.org, then reopen Terminal."
  exit 2
fi
if ! command -v git >/dev/null 2>&1; then
  echo "Install Git, then try again. On macOS: xcode-select --install"
  exit 2
fi
if [[ ! -d app/juice-shop ]]; then
  mkdir -p app
  git clone --depth 1 --branch v20.2.0 https://github.com/juice-shop/juice-shop.git app/juice-shop
fi
cd app/juice-shop
if [[ ! -f package.json ]] || ! node -e 'if(require("./package.json").version !== "20.2.0") process.exit(1)'; then
  echo "app/juice-shop is not version 20.2.0. Use a fresh project folder."
  exit 2
fi
if [[ ! -f .exam-install-complete || ! -d node_modules || ! -f build/app.js ]]; then
  # Our tests use Selenium. The upstream Cypress desktop app is not needed.
  export CYPRESS_INSTALL_BINARY=0
  available_kb=$(df -Pk . | awk 'NR == 2 {print $4}')
  if (( available_kb < 3 * 1024 * 1024 )); then
    echo "Not enough free disk space for the source installation."
    echo "Free at least 3 GiB, then run bash start-app.sh again."
    echo "The unused Cypress desktop download is disabled."
    exit 2
  fi
  echo "Installing dependencies without the unused Cypress desktop app."
  if [[ -f package-lock.json || -f npm-shrinkwrap.json ]]; then
    npm ci
  else
    # Some release tags omit the lockfile. npm install creates it on the first run.
    npm install
  fi
  test -f build/app.js
  touch .exam-install-complete
fi
echo "Starting Juice Shop. Wait for its ready message, then open http://127.0.0.1:3000"
exec npm start
