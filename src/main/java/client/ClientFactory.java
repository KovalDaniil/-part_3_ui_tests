package client;

import java.util.UUID;

public class ClientFactory {
    public static Client getRandomClient() {
        String unique = UUID.randomUUID().toString().substring(0, 8);
        String email = "user_" + unique + "@test.com";
        String password = "Password1";
        String name = "User" + unique;
        return new Client(email, password, name);
    }

    public static Client getRandomClientWithShortPassword() {
        String unique = UUID.randomUUID().toString().substring(0, 8);
        String email = "user_" + unique + "@test.com";
        String name = "User" + unique;
        return new Client(email, "12345", name);
    }
}
