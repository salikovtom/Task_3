package praktikum.client;

import praktikum.model.User;

import java.util.UUID;

public class TestData {

    public static User randomUser() {
        return new User(
                "user_" + UUID.randomUUID() + "@example.com",
                "password123",
                "Artem"
        );
    }
}
