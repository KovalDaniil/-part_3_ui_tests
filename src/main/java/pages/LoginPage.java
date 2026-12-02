package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    private final By emailInput = By.xpath(".//label[text()='Email']/../input");
    private final By passwordInput = By.xpath(".//label[text()='Пароль']/../input");
    private final By loginSubmitButton = By.xpath("//button[text()='Войти']");
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");
    private final By forgotPasswordLink = By.xpath("//a[text()='Восстановить пароль']");
    private final By orderButton = By.xpath("//button[text()='Оформить заказ']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Войти с email: {email}")
    public MainPage login(String email, String password) {
        setText(emailInput, email);
        setText(passwordInput, password);
        click(loginSubmitButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderButton));
        return new MainPage(driver);
    }

    @Step("Перейти на страницу регистрации")
    public RegisterPage clickRegisterLink() {
        click(registerLink);
        return new RegisterPage(driver);
    }

    @Step("Перейти на страницу восстановления пароля")
    public ForgotPasswordPage clickForgotPasswordLink() {
        click(forgotPasswordLink);
        return new ForgotPasswordPage(driver);
    }
}
