package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage extends BasePage {
    private final By nameInput = By.xpath(".//label[text()='Имя']/../input");
    private final By emailInput = By.xpath(".//label[text()='Email']/../input");
    private final By passwordInput = By.xpath(".//label[text()='Пароль']/../input");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By loginLink = By.xpath("//a[text()='Войти']");
    private final By errorMessage = By.xpath("//p[contains(@class, 'input__error')]");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Заполнить форму регистрации")
    public RegisterPage fillForm(String name, String email, String password) {
        setText(nameInput, name);
        setText(emailInput, email);
        setText(passwordInput, password);
        return this;
    }

    @Step("Зарегистрировать пользователя: {email}")
    public LoginPage register(String name, String email, String password) {
        fillForm(name, email, password);
        click(registerButton);
        wait.until(ExpectedConditions.urlContains("/login"));
        return new LoginPage(driver);
    }

    @Step("Отправить форму регистрации с ожидаемой ошибкой")
    public RegisterPage registerExpectingError(String name, String email, String password) {
        fillForm(name, email, password);
        click(registerButton);
        waitForElementVisible(errorMessage);
        return this;
    }

    @Step("Перейти на страницу входа")
    public LoginPage clickLoginLink() {
        click(loginLink);
        return new LoginPage(driver);
    }

    @Step("Получить текст ошибки при регистрации")
    public String getErrorMessage() {
        waitForElementVisible(errorMessage);
        return driver.findElement(errorMessage).getText();
    }
}
