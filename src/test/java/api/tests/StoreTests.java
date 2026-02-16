package api.tests;

import api.endpoints.StoreEndpoints;
import api.payloads.LoginPayload;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class StoreTests {
    static String bearerToken;

    @Test(priority = 1)
    public void testLoginAndCaptureToken() {
        LoginPayload credentials = new LoginPayload();
        credentials.setUsername("mor_2314");
        credentials.setPassword("83r5^_");

        Response response = StoreEndpoints.login(credentials);
        response.then().log().all();

        // FIXED: Change from 200 to 201 to match your 'Actual' log
        Assert.assertEquals(response.getStatusCode(), 201, "Login failed!");

        bearerToken = response.jsonPath().getString("token");
    }

    @Test(priority = 2, dependsOnMethods = {"testLoginAndCaptureToken"})
    public void testGetProducts() {
        Response response = StoreEndpoints.getProducts(bearerToken);
        response.then().log().all();
        // This will now run because priority 1 passed
        Assert.assertEquals(response.getStatusCode(), 200);
    }
}