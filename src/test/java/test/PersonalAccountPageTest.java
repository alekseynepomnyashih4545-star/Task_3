package test;

import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import pages.*;
import io.restassured.response.Response;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PersonalAccountPageTest {

    private WebDriver driver;
    private String email = "john.doe@mail.ru";
    private String password = "password123";
    private String firstName = "John Doe";
    private String userId;
    private String accessToken;
    private UserApi userApi = new UserApi();

    @BeforeEach
    public void setup() {
        String browserName = System.getProperty("browser", "yandex");
        driver = DriverFactory.getDriver(browserName);

        User userToCreate = new User(email, password, firstName);
        Response registerResponse = userApi.createUser(userToCreate);
        userId = registerResponse.jsonPath().getString("user.id");

        User loginUser = new User(email, password, firstName);
        Response loginResponse = userApi.loginUser(loginUser);
        accessToken = userApi.extractAndFormatToken(loginResponse);
        System.out.println("Access Token: " + accessToken);

        driver.get("https://stellarburgers.education-services.ru/");
    }

    @Test
    @Step("Тест выхода из системы")
    public void testLogout() {
        if (!driver.getCurrentUrl().contains("/account")) {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterEmail(email);
            loginPage.enterPassword(password);
            loginPage.clickLoginButton();
        }

        assertTrue(driver.getCurrentUrl().contains("/account"), "Авторизация не удалась!");

        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver);

        personalAccountPage.clickLogoutButton();

        assertTrue(driver.getCurrentUrl().contains("/login"), "Выход из системы не удался!");
    }

    @Test
    @Step("Тест перехода в конструктор из личного кабинета")
    public void testConstructorButton() {
        if (!driver.getCurrentUrl().contains("/account")) {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterEmail(email);
            loginPage.enterPassword(password);
            loginPage.clickLoginButton();
        }

        assertTrue(driver.getCurrentUrl().contains("/account"), "Авторизация не удалась!");

        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver);

        personalAccountPage.clickConstructorButton();

        assertTrue(driver.getCurrentUrl().contains("/constructor"), "Не удалось перейти на страницу конструктора.");
    }

    @AfterEach
    public void teardown() {
        driver.quit();

        if (userId != null && !userId.isEmpty()) {
            userApi.deleteUser(userId);
        }
    }
}