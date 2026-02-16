package api.endpoints;

import static io.restassured.RestAssured.given;
import api.payloads.LoginPayload;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class StoreEndpoints {
    public static Response login(LoginPayload payload) {
        return given().contentType(ContentType.JSON).body(payload).when().post(Routes.login_url);
    }

    public static Response getProducts(String token) {
        return given().header("Authorization", "Bearer " + token).when().get(Routes.products_url);
    }
}