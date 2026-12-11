#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
if [[ "$(uname -s)" != "Linux" ]]; then
  echo "This setup is for the Linux cloud workspace, not your Mac."
  exit 2
fi
if [[ "$(uname -m)" != "x86_64" ]]; then
  echo "Choose an x86_64 GitHub Codespaces machine for this Chrome installation."
  exit 2
fi
sudo apt-get update
sudo apt-get install -y python3 curl ca-certificates
if ! command -v google-chrome >/dev/null 2>&1; then
  chrome_package=$(mktemp /tmp/juice-chrome-XXXXXX.deb)
  trap 'rm -f "$chrome_package"' EXIT
  curl --fail --location --retry 3 \
    https://dl.google.com/linux/direct/google-chrome-stable_current_amd64.deb \
    --output "$chrome_package"
  chmod a+r "$chrome_package"
  sudo apt-get install -y "$chrome_package"
fi
java -version
mvn -version
google-chrome --version
echo "Cloud tools are ready. Juice Shop starts after the workspace opens."
