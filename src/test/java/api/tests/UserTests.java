package api.tests;

import api.endpoints.UserEndpoints;
import api.payloads.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserTests {
    public Faker faker;
    public User userPayload;

    @BeforeClass
    public void setupData() {
        faker = new Faker();
        userPayload = new User();
        userPayload.setId(faker.idNumber().hashCode());
        userPayload.setUsername(faker.name().username());
        userPayload.setEmail(faker.internet().safeEmailAddress());
        userPayload.setPassword(faker.internet().password(5, 10));
    }

    @Test(priority = 1)
    public void testPostUser() {
        Response response = UserEndpoints.createUser(userPayload);
        response.then().log().all();
        // This is the fix: FakeStoreAPI returns 201 for POST
        Assert.assertEquals(response.getStatusCode(), 201, "Status code mismatch!");
    }

    @Test(priority = 2)
    public void testGetExistingUser() {
        Response response = UserEndpoints.readUser("1");
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 3)
    public void testDeleteUser() {
        Response response = UserEndpoints.deleteUser("1");
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
    }
}