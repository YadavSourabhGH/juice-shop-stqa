# Postman demonstration

1. Start the local app with `bash start-app.sh`.
2. Open Postman and choose Import.
3. Select Juice_Shop.postman_collection.json from this folder.
4. Open the collection. The baseUrl variable already points to the local app.
5. Send each of the four requests and open its Test Results tab.

You can also use the collection runner. These requests are independent; no token
or environment file is needed. They duplicate four checks from the Java suite
for demonstration and are not four additional unique test cases.
