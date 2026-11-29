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

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LogoutTest extends BaseTest {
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
    @DisplayName("Выход из аккаунта по кнопке «Выйти» в личном кабинете")
    public void logoutTest() {
        new MainPage(driver).clickPersonalAccountButton();
        ProfilePage profilePage = new ProfilePage(driver).waitUntilOpened();
        profilePage.logout();
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }
}
