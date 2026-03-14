import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import client.UserApiClient;
import model.User;

import java.util.Random;

@ExtendWith(AllureJunit5.class)
public abstract class BaseTest {
    WebDriver driver;
    UserApiClient userApiClient;
    User testUser;
    String accessToken;

    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        driver = WebDriverFactory.createDriver(browser);
        userApiClient = new UserApiClient();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
        if (accessToken != null) {
            userApiClient.deleteUser(accessToken);
        }
    }

    protected User createUniqueUser() {
        Random random = new Random();
        String name = "user" + random.nextInt(100);
        String email = name + "@ya.ru";
        String password = "password" + random.nextInt(100);

        return new User(email, password, name);
    }
}