package client;

import com.github.javafaker.Faker;

public class ClientFaker {
    public static Client getRandomClient(){
        Faker faker = new Faker();
        final String email = faker.internet().emailAddress();
        final String password = faker.internet().password(10, 12);
        final String name = faker.name().fullName();
        return new Client(email, password, name);
    }

    public static Client getRandomClientWithWrongPassword(){
        Faker faker = new Faker();
        final String email = faker.internet().emailAddress();
        final String password = faker.internet().password(5, 7);
        final String name = faker.name().fullName();
        return new Client(email, password, name);
    }
}
