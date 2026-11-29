package tests;

import client.Api;
import client.Client;
import client.ClientFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.RegisterPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {
    private Client user;

    @BeforeEach
    public void createUser() {
        user = ClientFactory.getRandomClient();
        Api.createUser(user);
    }

    @AfterEach
    public void deleteUser() {
        String token = Api.loginAndGetToken(user);
        if (token != null) {
            Api.deleteUser(token);
        }
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    public void loginViaMainPageButtonTest() {
        MainPage mainPage = new MainPage(driver).open();
        LoginPage loginPage = mainPage.clickLoginButton();
        mainPage = loginPage.login(user.getEmail(), user.getPassword());
        assertTrue(mainPage.isAuthorized());
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    public void loginViaPersonalAccountButtonTest() {
        MainPage mainPage = new MainPage(driver).open();
        mainPage.clickPersonalAccountButton();
        LoginPage loginPage = new LoginPage(driver);
        mainPage = loginPage.login(user.getEmail(), user.getPassword());
        assertTrue(mainPage.isAuthorized());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void loginViaRegisterFormButtonTest() {
        MainPage mainPage = new MainPage(driver).open();
        LoginPage loginPage = mainPage.clickLoginButton();
        RegisterPage registerPage = loginPage.clickRegisterLink();
        loginPage = registerPage.clickLoginLink();
        mainPage = loginPage.login(user.getEmail(), user.getPassword());
        assertTrue(mainPage.isAuthorized());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void loginViaForgotPasswordFormButtonTest() {
        MainPage mainPage = new MainPage(driver).open();
        LoginPage loginPage = mainPage.clickLoginButton();
        loginPage = loginPage.clickForgotPasswordLink().clickLoginLink();
        mainPage = loginPage.login(user.getEmail(), user.getPassword());
        assertTrue(mainPage.isAuthorized());
    }
}
