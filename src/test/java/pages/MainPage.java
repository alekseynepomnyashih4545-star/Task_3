package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPage {
    private WebDriver driver;

    @FindBy(xpath = "//a[@href='/account']")
    private WebElement personalAccountLink;

    @FindBy(xpath = "//button[text()='Войти в аккаунт']")
    private WebElement loginButton;

    @FindBy(xpath = "//p[contains(text(), 'Конструктор')]")
    private WebElement constructorButton;

    @FindBy(xpath = "//span[text()='Булки']/ancestor::div[contains(@class, 'tab_tab')]")
    private WebElement bunsTab;

    @FindBy(xpath = "//span[text()='Соусы']/ancestor::div[contains(@class, 'tab_tab')]")
    private WebElement sauceTab;

    @FindBy(xpath = "//span[text()='Начинки']/ancestor::div[contains(@class, 'tab_tab')]")
    private WebElement fillingsTab;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Клик по ссылке 'Личный кабинет'")
    public void clickPersonalAccountLink() {
        personalAccountLink.click();
    }

    @Step("Клик по кнопке 'Войти в аккаунт'")
    public void clickLoginButton() {
        loginButton.click();
    }

    @Step("Клик по кнопке 'Конструктор'")
    public void clickConstructorButton() {
        constructorButton.click();
    }

    @Step("Клик по вкладке 'Булки'")
    public void clickBunsTab() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", bunsTab);
    }

    @Step("Клик по вкладке 'Соусы'")
    public void clickSaucesTab() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", sauceTab);
    }

    @Step("Клик по вкладке 'Начинки'")
    public void clickFillingsTab() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", fillingsTab);
    }

    public WebElement getBunsTab() {
        return bunsTab;
    }

    public WebElement getSauceTab() {
        return sauceTab;
    }

    public WebElement getFillingsTab() {
        return fillingsTab;
    }
}