package test;

import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.DriverFactory;
import pages.MainPage;
import pages.RegistrationPage;

import java.time.Duration;

public class RegistrationTest {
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
    @Step("Тест успешной регистрации")
    public void testSuccessfulRegistration() {
        driver.get("https://stellarburgers.education-services.ru/register");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(org.openqa.selenium.By.xpath("//input[@name='email']")));

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.enterName("Test User");
        registrationPage.enterEmail("test@example.com");
        registrationPage.enterPassword("password123");
        registrationPage.clickRegisterButton();
    }

    @Test
    @Step("Тест регистрации с некорректным паролем")
    public void testRegistrationWithInvalidPassword() {
        driver.get("https://stellarburgers.education-services.ru/register");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(org.openqa.selenium.By.xpath("//input[@name='email']")));

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.enterName("Test User");
        registrationPage.enterEmail("test@example.com");
        registrationPage.enterPassword("123");
        registrationPage.clickRegisterButton();
    }

    @AfterEach
    void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}