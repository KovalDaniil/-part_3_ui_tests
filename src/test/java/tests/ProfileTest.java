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
import pages.ProfilePage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProfileTest extends BaseTest {
    private Client user;

    @BeforeEach
    public void createUserAndLogin() {
        user = ClientFactory.getRandomClient();
        Api.createUser(user);
        MainPage mainPage = new MainPage(driver).open();
        LoginPage loginPage = mainPage.clickLoginButton();
        loginPage.login(user.getEmail(), user.getPassword());
    }

    @AfterEach
    public void deleteUser() {
        String token = Api.loginAndGetToken(user);
        if (token != null) {
            Api.deleteUser(token);
        }
    }

    @Test
    @DisplayName("Переход в личный кабинет по клику на «Личный кабинет»")
    public void navigateToProfileTest() {
        new MainPage(driver).clickPersonalAccountButton();
        new ProfilePage(driver).waitUntilOpened();
        assertTrue(driver.getCurrentUrl().contains("/account"));
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по кнопке «Конструктор»")
    public void navigateFromProfileToConstructorTest() {
        new MainPage(driver).clickPersonalAccountButton();
        ProfilePage profilePage = new ProfilePage(driver).waitUntilOpened();
        profilePage.clickConstructorButton();
        assertEquals(MainPage.BASE_URL, driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по логотипу Stellar Burgers")
    public void navigateFromProfileToConstructorViaLogoTest() {
        new MainPage(driver).clickPersonalAccountButton();
        new ProfilePage(driver).waitUntilOpened();
        new MainPage(driver).clickLogo();
        assertEquals(MainPage.BASE_URL, driver.getCurrentUrl());
    }
}
