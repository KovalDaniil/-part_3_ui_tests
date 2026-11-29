package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {
    public static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";

    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By constructorLogo = By.cssSelector("[class*='AppHeader_header__logo']");
    private final By orderButton = By.xpath("//button[text()='Оформить заказ']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть главную страницу")
    public MainPage open() {
        driver.get(BASE_URL);
        return this;
    }

    @Step("Нажать кнопку 'Войти в аккаунт'")
    public LoginPage clickLoginButton() {
        click(loginButton);
        return new LoginPage(driver);
    }

    @Step("Нажать кнопку 'Личный кабинет'")
    public void clickPersonalAccountButton() {
        click(personalAccountButton);
    }

    @Step("Проверить, что пользователь авторизован")
    public boolean isAuthorized() {
        waitForElementVisible(orderButton);
        return driver.findElement(orderButton).isDisplayed();
    }

    @Step("Нажать на логотип Stellar Burgers")
    public MainPage clickLogo() {
        click(constructorLogo);
        wait.until(ExpectedConditions.urlToBe(BASE_URL));
        return this;
    }
}
