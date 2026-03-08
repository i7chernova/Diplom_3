import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
public class ConstructorTest extends BaseTest {

    @BeforeEach
    public void openMainPage() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
    }

    @Test
    @Description("Проверка работы перехода к разделу Булки")
    public void testNavigateToBuns() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();  // Сначала переходим на другую вкладку
        mainPage.clickBunsTab();

        assertTrue(mainPage.isBunsTabSelected(), "Вкладка 'Булки' не выбрана");
        assertTrue(mainPage.isBunsSectionVisible(), "Раздел 'Булки' не виден");
    }

    @Test
    @Description("Проверка работы перехода к разделу Соусы")
    public void testNavigateToSauces() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();

        assertTrue(mainPage.isSaucesTabSelected(), "Вкладка 'Соусы' не выбрана");
        assertTrue(mainPage.isSaucesSectionVisible(), "Раздел 'Соусы' не виден");
    }

    @Test
    @Description("Проверка работы перехода к разделу Начинки")
    public void testNavigateToFillings() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsTab();

        assertTrue(mainPage.isFillingsTabSelected(), "Вкладка 'Начинки' не выбрана");
        assertTrue(mainPage.isFillingsSectionVisible(), "Раздел 'Начинки' не виден");
    }
}