import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
public class LoginTest extends BaseTest {

    @BeforeEach
    public void createUser() {
        testUser = createUniqueUser();
        Response response = userApiClient.createUser(testUser);
        accessToken = response.jsonPath().getString("accessToken");
    }

    @Test
    @Description("Проверка входа через главную страницу")
    public void testLoginViaMainPageButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        LoginPage loginPage = mainPage.clickLoginButton();
        MainPage mainPageAfterLogin = loginPage.login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPageAfterLogin.isDisplayed(), "Главная страница не отобразилась после входа");
    }

    @Test
    @Description("Проверка входа через личный кабинет")
    public void testLoginViaPersonalAccount() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        LoginPage loginPage = mainPage.clickPersonalAccountForUnauthorized();
        MainPage mainPageAfterLogin = loginPage.login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPageAfterLogin.isDisplayed(), "Главная страница не отобразилась после входа");
    }

    @Test
    @Description("Проверка входа через кнопку в форме регистрации")
    public void testLoginViaRegistrationForm() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        LoginPage loginPage = mainPage.clickLoginButton();
        RegisterPage registerPage = loginPage.clickRegisterLink();
        LoginPage loginPageFromRegister = registerPage.clickLoginLink();
        MainPage mainPageAfterLogin = loginPageFromRegister.login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPageAfterLogin.isDisplayed(), "Главная страница не отобразилась после входа");
    }

    @Test
    @Description("Проверка входа через кнопку в форме восстановления пароля")
    public void testLoginViaForgotPasswordForm() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        LoginPage loginPage = mainPage.clickLoginButton();
        ForgotPasswordPage forgotPasswordPage = loginPage.clickForgotPasswordLink();
        LoginPage loginPageFromForgot = forgotPasswordPage.clickLoginLink();
        MainPage mainPageAfterLogin = loginPageFromForgot.login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPageAfterLogin.isDisplayed(), "Главная страница не отобразилась после входа");
    }
}