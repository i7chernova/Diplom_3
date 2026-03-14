package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    // Локаторы
    private final By emailInput = By.xpath(".//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.xpath(".//label[text()='Пароль']/following-sibling::input");
    private final By loginButton = By.xpath("//button[contains(@class, 'button_button')]");
    private final By registerLink = By.xpath(".//a[text()='Зарегистрироваться']");
    private final By forgotPasswordLink = By.xpath(".//a[text()='Восстановить пароль']");
    private final By loginForm = By.xpath(".//form[contains(@class, 'Auth_form')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Заполнить email: {email}")
    public LoginPage setEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
        return this;
    }

    @Step("Заполнить пароль")
    public LoginPage setPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
        return this;
    }

    @Step("Кликнуть на кнопку 'Войти'")
    public MainPage clickLoginButton() {
        driver.findElement(loginButton).click();
        return new MainPage(driver);
    }

    @Step("Кликнуть на ссылку регистрации")
    public RegisterPage clickRegisterLink() {
        driver.findElement(registerLink).click();
        return new RegisterPage(driver);
    }

    @Step("Кликнуть на ссылку восстановления пароля")
    public ForgotPasswordPage clickForgotPasswordLink() {
        driver.findElement(forgotPasswordLink).click();
        return new ForgotPasswordPage(driver);
    }

    @Step("Выполнить вход с email: {email} и паролем: {password}")
    public MainPage login(String email, String password) {
        setEmail(email);
        setPassword(password);
        return clickLoginButton();
    }

    @Step("Проверить, что страница входа отображается")
    public boolean isDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginForm)).isDisplayed();
    }
}