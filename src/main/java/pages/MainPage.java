package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {
    // Локаторы
    private final By loginButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");
    private final By constructorButton = By.xpath(".//p[text()='Конструктор']");
    private final By bunsTab = By.cssSelector("div.tab_tab__1SPyG:first-child");
    private final By saucesTab = By.cssSelector("div.tab_tab__1SPyG:nth-child(2)");
    private final By fillingsTab = By.cssSelector("div.tab_tab__1SPyG:last-child");
    private final By bunsSection = By.xpath(".//h2[text()='Булки']");
    private final By saucesSection = By.xpath(".//h2[text()='Соусы']");
    private final By fillingsSection = By.xpath(".//h2[text()='Начинки']");
    private final By orderButton = By.cssSelector(".button_button__33qZ0.button_button_type_primary__1O7Bx");

    String activeClass = "tab_tab_type_current__2BEPc";

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть главную страницу")
    public MainPage open() {
        driver.get("https://stellarburgers.education-services.ru");
        return this;
    }

    @Step("Кликнуть на кнопку 'Войти в аккаунт'")
    public LoginPage clickLoginButton() {
        driver.findElement(loginButton).click();
        return new LoginPage(driver);
    }

    @Step("Кликнуть на 'Личный кабинет' (для неавторизованного пользователя)")
    public LoginPage clickPersonalAccountForUnauthorized() {
        driver.findElement(personalAccountButton).click();
        return new LoginPage(driver);
    }

    @Step("Кликнуть на 'Личный кабинет' (для авторизованного пользователя)")
    public ProfilePage clickPersonalAccountForAuthorized() {
        driver.findElement(personalAccountButton).click();
        return new ProfilePage(driver);
    }

    @Step("Кликнуть на вкладку 'Булки'")
    public MainPage clickBunsTab() {
        driver.findElement(bunsTab).click();
        wait.until(ExpectedConditions.attributeContains(
                By.cssSelector("div.tab_tab__1SPyG:first-child"), "class", "tab_tab_type_current__2BEPc"));
        return this;
    }

    @Step("Кликнуть на вкладку 'Соусы'")
    public MainPage clickSaucesTab() {
        driver.findElement(saucesTab).click();
        return this;
    }

    @Step("Кликнуть на вкладку 'Начинки'")
    public MainPage clickFillingsTab() {
        driver.findElement(fillingsTab).click();
        return this;
    }

    @Step("Проверить, что выбрана вкладка 'Булки'")
    public boolean isBunsTabSelected() {
        String selectedBuns = driver.findElement(bunsTab).getAttribute("class");
        System.out.println(selectedBuns);
        return selectedBuns.contains(activeClass);
    }

    @Step("Проверить, что выбрана вкладка 'Соусы'")
    public boolean isSaucesTabSelected() {
        return driver.findElement(saucesTab).getAttribute("class").contains("current");
    }

    @Step("Проверить, что выбрана вкладка 'Начинки'")
    public boolean isFillingsTabSelected() {
        return driver.findElement(fillingsTab).getAttribute("class").contains("current");
    }

    @Step("Проверить видимость раздела 'Булки'")
    public boolean isBunsSectionVisible() {
        return driver.findElement(bunsSection).isDisplayed();
    }

    @Step("Проверить видимость раздела 'Соусы'")
    public boolean isSaucesSectionVisible() {
        return driver.findElement(saucesSection).isDisplayed();
    }

    @Step("Проверить видимость раздела 'Начинки'")
    public boolean isFillingsSectionVisible() {
        return driver.findElement(fillingsSection).isDisplayed();
    }

    @Step("Ожидать загрузки главной страницы")
    public MainPage waitForLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(constructorButton));
        return this;
    }

    @Step("Проверить, что главная страница загружена")
    public boolean isDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderButton)).isDisplayed();
    }
}