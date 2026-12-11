package juiceshop;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.openqa.selenium.json.Json;

/** A small HTTP helper. Java provides HTTP; Selenium's JSON utility reads responses. */
public class ApiClient {
    public static final String PASSWORD = "ExamPass123!";
    public static final String PRODUCT = "Apple Juice (1000ml)";
    private final HttpClient client = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1)
            .connectTimeout(Duration.ofSeconds(10)).build();
    private final Json json = new Json();
    private final String baseUrl;

    public ApiClient() {
        baseUrl = System.getProperty("baseUrl", "http://127.0.0.1:3000").replaceAll("/+$", "");
        URI uri = URI.create(baseUrl);
        if (!"http".equals(uri.getScheme()) ||
                !List.of("localhost", "127.0.0.1").contains(uri.getHost()) ||
                uri.getUserInfo() != null || uri.getQuery() != null || uri.getFragment() != null ||
                !(uri.getPath().isEmpty() || uri.getPath().equals("/"))) {
            throw new IllegalArgumentException("Use a local HTTP origin, e.g. http://127.0.0.1:3000");
        }
    }

    public String baseUrl() { return baseUrl; }

    public HttpResponse<String> request(String method, String path, Object body, String token)
            throws Exception {
        if (!path.startsWith("/") || path.startsWith("//")) {
            throw new IllegalArgumentException("API path must start with a single /");
        }
        HttpRequest.Builder request = HttpRequest.newBuilder(URI.create(baseUrl + path))
                .timeout(Duration.ofSeconds(15)).header("Accept", "application/json");
        if (token != null) request.header("Authorization", "Bearer " + token);
        if (body == null) {
            request.method(method, HttpRequest.BodyPublishers.noBody());
        } else {
            request.header("Content-Type", "application/json")
                    .method(method, HttpRequest.BodyPublishers.ofString(json.toJson(body)));
        }
        return client.send(request.build(), HttpResponse.BodyHandlers.ofString());
    }

    public HttpResponse<String> get(String path) throws Exception {
        return request("GET", path, null, null);
    }

    public Map<String, Object> object(HttpResponse<String> response) {
        return json.toType(response.body(), Json.MAP_TYPE);
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Object> map(Object value) { return (Map<String, Object>) value; }

    @SuppressWarnings("unchecked")
    public static List<Map<String, Object>> list(Object value) {
        return (List<Map<String, Object>>) value;
    }

    public static int number(Object value) { return ((Number) value).intValue(); }

    public static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }

    public static String newEmail() {
        return "exam-" + UUID.randomUUID() + "@example.test";
    }

    public static void expectStatus(HttpResponse<String> response, int expected) {
        if (response.statusCode() != expected) {
            throw new AssertionError("Expected HTTP " + expected + ", got " + response.statusCode());
        }
    }

    public void checkServer() throws Exception {
        try {
            expectStatus(get("/rest/products/search?q=apple"), 200);
        } catch (Exception error) {
            throw new IllegalStateException("Start Juice Shop first: ./start-app.sh", error);
        }
    }

    public HttpResponse<String> register(String email) throws Exception {
        return request("POST", "/api/Users/", Map.of("email", email,
                "password", PASSWORD, "passwordRepeat", PASSWORD), null);
    }

    public HttpResponse<String> login(String email, String password) throws Exception {
        return request("POST", "/rest/user/login",
                Map.of("email", email, "password", password), null);
    }

    public record Account(String email, String token, int basketId) { }

    public Account createAccount() throws Exception {
        String email = newEmail();
        expectStatus(register(email), 201);
        var response = login(email, PASSWORD);
        expectStatus(response, 200);
        var auth = map(object(response).get("authentication"));
        return new Account(email, (String) auth.get("token"), number(auth.get("bid")));
    }

    public int productId() throws Exception {
        var response = get("/rest/products/search?q=" + encode(PRODUCT));
        expectStatus(response, 200);
        return list(object(response).get("data")).stream()
                .filter(product -> PRODUCT.equals(product.get("name")))
                .mapToInt(product -> number(product.get("id"))).findFirst()
                .orElseThrow(() -> new IllegalStateException("Default Apple Juice product is missing"));
    }
}
