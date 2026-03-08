package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends BasePage {
    // Локаторы
    private final By logoutButton = By.xpath("//button[contains(@class, 'Account_button')]");
    private final By constructorButton = By.xpath(".//p[text()='Конструктор']");
    private final By logo = By.className("AppHeader_header__logo__2D0X2");
    private final By profileInfo = By.xpath("//a[contains(@class, 'Account_link') and @href='/account/profile']");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Кликнуть на кнопку 'Выход'")
    public LoginPage clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        return new LoginPage(driver);
    }

    @Step("Кликнуть на 'Конструктор'")
    public MainPage clickConstructor() {
        driver.findElement(constructorButton).click();
        return new MainPage(driver);
    }

    @Step("Кликнуть на логотип")
    public MainPage clickLogo() {
        driver.findElement(logo).click();
        return new MainPage(driver);
    }

    @Step("Проверить, что открыт личный кабинет")
    public boolean isProfilePageOpened() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(profileInfo)).isDisplayed();
    }
}