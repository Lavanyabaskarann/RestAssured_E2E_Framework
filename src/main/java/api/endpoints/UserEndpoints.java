package api.endpoints;

import static io.restassured.RestAssured.given;
import api.payloads.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndpoints {

    public static Response createUser(User payload) {
        return given().contentType(ContentType.JSON).body(payload).when().post(Routes.post_url);
    }

    public static Response readUser(String userName) {
        return given().pathParam("username", userName).when().get(Routes.get_url);
    }

    // MAKE SURE THIS METHOD IS HERE
    public static Response deleteUser(String userName) {
        return given().pathParam("username", userName).when().delete(Routes.delete_url);
    }
}