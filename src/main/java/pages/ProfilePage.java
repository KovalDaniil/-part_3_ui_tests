package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends BasePage {
    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By constructorButton = By.xpath("//p[text()='Конструктор']");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Дождаться открытия личного кабинета")
    public ProfilePage waitUntilOpened() {
        wait.until(ExpectedConditions.urlContains("/account"));
        waitForElementVisible(logoutButton);
        return this;
    }

    @Step("Выйти из аккаунта")
    public LoginPage logout() {
        click(logoutButton);
        wait.until(ExpectedConditions.urlContains("/login"));
        return new LoginPage(driver);
    }

    @Step("Перейти в Конструктор")
    public MainPage clickConstructorButton() {
        click(constructorButton);
        wait.until(ExpectedConditions.urlToBe(MainPage.BASE_URL));
        return new MainPage(driver);
    }
}
