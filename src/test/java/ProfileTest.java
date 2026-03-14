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
public class ProfileTest extends BaseTest {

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
    @Description("Проверка перехода в личный кабинет по клику")
    public void testNavigateToProfile() {
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
        ProfilePage profilePage = mainPage.clickPersonalAccountForAuthorized();

        assertTrue(profilePage.isProfilePageOpened(), "Не удалось перейти в личный кабинет");
    }

    @Test
    @Description("Проверка перехода в конструктор через кнопку Конструктор")
    public void testNavigateToConstructorViaButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
        ProfilePage profilePage = mainPage.clickPersonalAccountForAuthorized();
        MainPage mainPageAfterClick = profilePage.clickConstructor();

        assertTrue(mainPageAfterClick.isDisplayed(), "Не удалось перейти в конструктор через кнопку");
    }

    @Test
    @Description("Проверка перехода в конструктор через логотип")
    public void testNavigateToConstructorViaLogo() {
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
        ProfilePage profilePage = mainPage.clickPersonalAccountForAuthorized();
        MainPage mainPageAfterClick = profilePage.clickLogo();

        assertTrue(mainPageAfterClick.isDisplayed(), "Не удалось перейти в конструктор через логотип");
    }
}