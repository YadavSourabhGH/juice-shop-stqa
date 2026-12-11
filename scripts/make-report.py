"""Turn real TestNG XML output into a small, readable HTML report."""
import argparse
from datetime import datetime, timezone
from html import escape
import json
from pathlib import Path
import sys
import xml.etree.ElementTree as ET

parser = argparse.ArgumentParser()
parser.add_argument("--mode", default="all")
parser.add_argument("--exit-code", type=int, default=0)
args = parser.parse_args()
source = Path("target/surefire-reports/testng-results.xml")
Path("reports").mkdir(exist_ok=True)
summary = {"run_at": datetime.now(timezone.utc).isoformat(), "mode": args.mode,
           "maven_exit_code": args.exit_code, "tests": [], "configuration_errors": []}

if source.exists():
    root = ET.parse(source).getroot()
    for test_class in root.findall(".//class"):
        for method in test_class.findall("test-method"):
            status = method.get("status", "UNKNOWN")
            item = {"class": test_class.get("name", ""), "name": method.get("name", ""),
                    "description": method.get("description", ""), "status": status,
                    "duration_ms": method.get("duration-ms", "0")}
            if method.get("is-config") == "true":
                if status != "PASS":
                    summary["configuration_errors"].append(item)
            else:
                summary["tests"].append(item)

counts = {state: sum(test["status"] == state for test in summary["tests"])
          for state in ("PASS", "FAIL", "SKIP")}
summary["counts"] = counts
successful = (bool(summary["tests"]) and args.exit_code == 0 and
              not summary["configuration_errors"] and counts["FAIL"] == counts["SKIP"] == 0)
summary["result"] = "PASSED" if successful else "INCOMPLETE / FAILED"
rows = "".join("<tr>" + "".join("<td>" + escape(str(test[key])) + "</td>"
                for key in ("description", "name", "status", "duration_ms")) + "</tr>"
               for test in summary["tests"])
if not rows:
    rows = '<tr><td colspan="4">No test results were produced. Read last-run.log.</td></tr>'
note = ("A passing security demo means the known vulnerability was reproduced."
        if args.mode == "security" else "Only executed tests are counted. Skipped tests are not passes.")
page = """<!doctype html><html lang="en"><meta charset="utf-8"><title>Juice Shop test result</title>
<style>body{max-width:1100px;margin:40px auto;padding:0 24px;font:16px/1.5 system-ui;color:#222}
table{border-collapse:collapse;width:100%;font-size:14px}td,th{padding:10px;border:1px solid #ccc;text-align:left}
th{background:#eee}h1{font-size:28px}code{background:#eee;padding:2px 5px}</style>
<h1>Juice Shop test result</h1>"""
page += "<p><strong>" + summary["result"] + "</strong> | Mode: " + escape(args.mode) + "</p>"
page += "<p>Run time (UTC): " + escape(summary["run_at"]) + "</p>"
page += f"<p>Passed: {counts['PASS']} | Failed: {counts['FAIL']} | Skipped: {counts['SKIP']}</p>"
page += "<p>Configuration errors: " + str(len(summary["configuration_errors"])) + "</p>"
page += "<p>" + note + "</p><p><a href='last-run.log'>Execution log</a></p>"
page += "<table><tr><th>Test case</th><th>Method</th><th>Status</th><th>Time (ms)</th></tr>" + rows + "</table>"
page += "<p>Browser screenshots: <code>target/screenshots/</code>. Detailed XML: <code>target/surefire-reports/</code>.</p></html>"
Path("reports/latest.json").write_text(json.dumps(summary, indent=2), encoding="utf-8")
Path("reports/latest.html").write_text(page, encoding="utf-8")
# A missing/partial XML file must never turn a broken run into a successful command.
if not successful and args.exit_code == 0:
    sys.exit(1)
