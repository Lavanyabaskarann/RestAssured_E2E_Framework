package api.tests;

import api.endpoints.StoreEndpoints;
import api.payloads.LoginPayload;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class E2E_OrderFlowTests {
    String bearerToken; // Global variable to store the token

    @Test(priority = 1)
    public void test_UserLogin() {
        LoginPayload credentials = new LoginPayload();
        credentials.setUsername("mor_2314"); // Example user from FakeStoreAPI
        credentials.setPassword("83r5^_");

        // Sending the request
        Response response = StoreEndpoints.login(credentials);

        // 1. Validate status code
        Assert.assertEquals(response.getStatusCode(), 200);

        // 2. CHAINING: Extracting the token for use in next tests
        bearerToken = response.jsonPath().getString("token");

        System.out.println("Login Successful! Captured Token: " + bearerToken);
    }
}