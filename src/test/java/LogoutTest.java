import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.MainPage;
import pages.LoginPage;
import pages.ProfilePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
public class LogoutTest extends BaseTest {

    @BeforeEach
    public void createAndLoginUser() {
        testUser = createUniqueUser();
        Response response = userApiClient.createUser(testUser);
        accessToken = response.jsonPath().getString("accessToken");

        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        LoginPage loginPage = mainPage.clickLoginButton();
        loginPage.login(testUser.getEmail(), testUser.getPassword());
    }

    @Test
    @Description("Проверка выхода по кнопке 'Выйти' в личном кабинете")
    public void testLogoutFromProfile() {
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
        ProfilePage profilePage = mainPage.clickPersonalAccountForAuthorized();
        profilePage.isProfilePageOpened();
        LoginPage loginPage = profilePage.clickLogoutButton();

        assertTrue(loginPage.isDisplayed(), "Не удалось выйти из аккаунта");
    }
}