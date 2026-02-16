package test;

import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import pages.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {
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
    @Step("Тест входа через кнопку 'Войти в аккаунт'")
    public void testLoginFromMainPage() {
        mainPage.clickLoginButton();
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    @Step("Тест входа через ссылку 'Личный кабинет'")
    public void testLoginFromPersonalAccountLink() {
        mainPage.clickPersonalAccountLink();
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    @Step("Тест входа через ссылку 'Войти' на странице регистрации")
    public void testLoginFromRegistrationPage() {
        driver.get("https://stellarburgers.education-services.ru/register");
        RegistrationPage registrationPage = new RegistrationPage(driver);
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500);");
        registrationPage.clickLoginLink();
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    @Step("Тест входа через ссылку 'Войти' на странице восстановления пароля")
    public void testLoginFromForgotPasswordPage() {
        driver.get("https://stellarburgers.education-services.ru/forgot-password");
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.clickLoginLink();
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @AfterEach
    void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}