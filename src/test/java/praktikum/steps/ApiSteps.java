package praktikum.steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.client.StellarApiClient;
import praktikum.model.User;

import static org.junit.Assert.*;

public class ApiSteps {

    private final StellarApiClient client = new StellarApiClient();

    @Step("Создать пользователя через API")
    public String createUser(User user) {
        Response response = client.register(user);

        assertEquals(200, response.statusCode());
        assertTrue(response.jsonPath().getBoolean("success"));

        String token = response.jsonPath().getString("accessToken");
        return normalizeToken(token);
    }

    @Step("Залогиниться через API")
    public String login(User user) {
        Response response = client.login(user);

        assertEquals(200, response.statusCode());
        assertTrue(response.jsonPath().getBoolean("success"));

        String token = response.jsonPath().getString("accessToken");
        return normalizeToken(token);
    }

    @Step("Удалить пользователя через API")
    public void deleteUser(String accessToken) {
        Response response = client.deleteUser(accessToken);

        int code = response.statusCode();
        assertTrue("Удаление пользователя должно вернуть 200 или 202, но было: " + code,
                code == 200 || code == 202);
    }

    // на случай если вдруг accessToken приходит без Bearer
    private String normalizeToken(String token) {
        if (token == null) return null;
        return token.startsWith("Bearer ") ? token : "Bearer " + token;
    }
}
