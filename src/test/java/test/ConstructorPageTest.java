package test;

import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import pages.DriverFactory;
import pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConstructorPageTest {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        String browserName = System.getProperty("browser", "yandex");
        driver = DriverFactory.getDriver(browserName);
        driver.get("https://stellarburgers.education-services.ru/");
        mainPage = new MainPage(driver);
    }

    @Test
    @Step("Проверка активации вкладки 'Булки'")
    public void testBunsTabIsClickable() {
        assertTrue(mainPage.getBunsTab().isDisplayed());
        assertTrue(mainPage.getBunsTab().isEnabled());

        mainPage.clickBunsTab();
        assertTrue(mainPage.getBunsTab().getAttribute("class").contains("tab_tab_type_current"),
                "Вкладка 'Булки' не стала активной");
    }

    @Test
    @Step("Проверка активации вкладки 'Соусы'")
    public void testSauceTabIsClickable() {
        assertTrue(mainPage.getSauceTab().isDisplayed());
        assertTrue(mainPage.getSauceTab().isEnabled());

        mainPage.clickSaucesTab();
        assertTrue(mainPage.getSauceTab().getAttribute("class").contains("tab_tab_type_current"),
                "Вкладка 'Соусы' не стала активной");
    }

    @Test
    @Step("Проверка активации вкладки 'Начинки'")
    public void testFillingsTabIsClickable() {
        assertTrue(mainPage.getFillingsTab().isDisplayed());
        assertTrue(mainPage.getFillingsTab().isEnabled());

        mainPage.clickFillingsTab();
        assertTrue(mainPage.getFillingsTab().getAttribute("class").contains("tab_tab_type_current"),
                "Вкладка 'Начинки' не стала активной");
    }

    @AfterEach
    void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}