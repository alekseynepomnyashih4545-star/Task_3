package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.qameta.allure.Step;

public class RegistrationPage {
    private WebDriver driver;

    @FindBy(xpath = "//input[@name='name']")
    private WebElement nameInput;

    @FindBy(xpath = "//input[@name='email']")
    private WebElement emailInput;

    @FindBy(xpath = "//input[@name='password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[.='Зарегистрироваться']")
    private WebElement registerButton;

    @FindBy(css = "a[href='/login']")
    private WebElement loginLink;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Метод для перехода на страницу входа")
    public void clickLoginLink() {
        loginLink.click();
    }

    @Step("Метод для ввода Name")
    public void enterName(String name) {
        nameInput.clear();
        nameInput.sendKeys(name);
    }

    @Step("Метод для ввода Email")
    public void enterEmail(String email) {
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    @Step("Метод для ввода Password")
    public void enterPassword(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    @Step("Нажатие на регистрацию")
    public void clickRegisterButton() {
        registerButton.click();
    }
}