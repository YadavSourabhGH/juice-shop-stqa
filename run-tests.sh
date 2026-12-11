#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
mode="${1:-all}"
case "$mode" in
  all|ui|api|security) ;;
  *) echo "Usage: ./run-tests.sh [all|ui|api|security]"; exit 2 ;;
esac
for program in java mvn python3; do
  if ! command -v "$program" >/dev/null 2>&1; then
    echo "Missing $program. Read README.md for installation steps."
    exit 2
  fi
done
mkdir -p reports
# Remove the previous summary so a blocked run cannot display an older green report.
rm -f reports/latest.html reports/latest.json
python3 scripts/check-app.py

arguments=(test)
if [[ "$mode" == "ui" || "$mode" == "api" ]]; then arguments+=("-Dgroups=$mode"); fi
if [[ "$mode" == "security" ]]; then arguments+=("-Dtest=SecurityDemo"); fi
if [[ "${HEADLESS:-false}" == "true" ]]; then arguments+=("-Dheadless=true"); fi

# Clear old test output, retaining compiled classes and downloaded dependencies.
rm -rf target/surefire-reports target/screenshots
status=0
mvn "${arguments[@]}" > reports/last-run.log 2>&1 || status=$?
cat reports/last-run.log
python3 scripts/make-report.py --mode "$mode" --exit-code "$status"
echo "Open reports/latest.html to see the result."
exit "$status"
