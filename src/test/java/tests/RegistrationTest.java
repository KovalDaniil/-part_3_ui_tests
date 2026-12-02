package tests;

import client.Api;
import client.Client;
import client.ClientFactory;
import io.qameta.allure.Description;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.RegisterPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationTest extends BaseTest {
    private Client client;

    @AfterEach
    public void deleteUser() {
        if (client == null) {
            return;
        }
        String token = Api.loginAndGetToken(client);
        if (token != null) {
            Api.deleteUser(token);
        }
    }

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    @Description("Проверяем, что после регистрации происходит переход на страницу входа")
    public void successfulRegistrationTest() {
        client = ClientFactory.getRandomClient();
        MainPage mainPage = new MainPage(driver).open();
        LoginPage loginPage = mainPage.clickLoginButton();
        RegisterPage registerPage = loginPage.clickRegisterLink();
        registerPage.register(client.getName(), client.getEmail(), client.getPassword());
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    @DisplayName("Ошибка при регистрации с коротким паролем")
    public void registrationWithShortPasswordTest() {
        client = ClientFactory.getRandomClientWithShortPassword();
        MainPage mainPage = new MainPage(driver).open();
        LoginPage loginPage = mainPage.clickLoginButton();
        RegisterPage registerPage = loginPage.clickRegisterLink();
        registerPage.registerExpectingError(client.getName(), client.getEmail(), client.getPassword());
        String error = registerPage.getErrorMessage();
        assertTrue(error.contains("Некорректный пароль"));
        client = null;
    }
}
