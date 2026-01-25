package praktikum.client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import praktikum.model.User;

import static io.restassured.RestAssured.given;

public class StellarApiClient {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru";
    private static final String REGISTER = "/api/auth/register";
    private static final String LOGIN = "/api/auth/login";
    private static final String USER = "/api/auth/user";

    public StellarApiClient() {
        RestAssured.baseURI = BASE_URL;
    }

    public Response register(User user) {
        return given()
                .contentType(ContentType.JSON)
                .body(user)
                .post(REGISTER);
    }

    public Response login(User user) {
        return given()
                .contentType(ContentType.JSON)
                .body(user)
                .post(LOGIN);
    }

    public Response deleteUser(String accessToken) {
        return given()
                .header("Authorization", accessToken)
                .delete(USER);
    }
}
