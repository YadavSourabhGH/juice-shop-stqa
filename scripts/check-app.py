"""Check the local app before opening browsers or running tests."""
import json
import sys
from urllib.request import urlopen

try:
    with urlopen("http://127.0.0.1:3000/rest/products/search?q=apple", timeout=10) as response:
        data = json.load(response)
        if not isinstance(data.get("data"), list):
            raise ValueError("The response is not a Juice Shop product list")
except Exception as error:
    print("Tests were not run: Juice Shop is not ready at http://127.0.0.1:3000")
    print("Open another terminal and run: ./start-app.sh")
    print("Reason:", error)
    sys.exit(2)
print("Local Juice Shop is ready.")
