import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.MainPage;
import pages.RegisterPage;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
public class RegistrationTest extends BaseTest {

    @Test
    @Description("Проверка успешной регистрации с валидными данными")
    public void testSuccessfulRegistration() {
        testUser = createUniqueUser();

        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        LoginPage loginPage = mainPage.clickLoginButton();
        RegisterPage registerPage = loginPage.clickRegisterLink();
        registerPage.setName(testUser.getName());
        registerPage.setEmail(testUser.getEmail());
        registerPage.setPassword(testUser.getPassword());
        LoginPage loginPageAfterRegistration = registerPage.clickRegisterButton();

        assertTrue(loginPageAfterRegistration.isDisplayed(), "Страница входа не открылась после регистрации");
        accessToken = userApiClient.getToken(testUser);
    }

    @ParameterizedTest
    @ValueSource(strings = {"12345", "1234", "123", "12", "1"})
    @Description("Проверка появления ошибки для пароля меньше 6 символов")
    public void testRegistrationWithInvalidPassword(String invalidPassword) {
        testUser = createUniqueUser();
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        LoginPage loginPage = mainPage.clickLoginButton();
        RegisterPage registerPage = loginPage.clickRegisterLink();
        registerPage.setName(testUser.getName());
        registerPage.setEmail(testUser.getEmail());
        registerPage.setPassword(invalidPassword);
        registerPage.clickRegisterButton();

        assertTrue(registerPage.isPasswordErrorDisplayed(), "Ошибка о некорректном пароле не отобразилась");
    }
}