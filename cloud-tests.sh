#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
if [[ "${CODESPACES:-false}" != "true" ]]; then
  echo "Run this script in GitHub Codespaces. For your Mac use run-tests.sh."
  exit 2
fi
status=0
HEADLESS=true bash run-tests.sh "${1:-all}" || status=$?
if [[ -f reports/latest.html ]]; then
  if ! curl --fail --silent --max-time 3 http://127.0.0.1:8000/latest.html >/dev/null; then
    nohup python3 -m http.server 8000 --bind 127.0.0.1 --directory reports \
      >/tmp/juice-report-server.log 2>&1 < /dev/null &
  fi
  echo "Report: open port 8000 in the Ports tab, then choose latest.html."
else
  echo "No report was produced. Read the startup or test error above."
fi
exit "$status"
