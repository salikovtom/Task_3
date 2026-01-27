package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Поля
    private final By emailInput = By.xpath(".//label[contains(text(),'Email')]/following-sibling::input");
    private final By passwordInput = By.xpath(".//label[contains(text(),'Пароль')]/following-sibling::input");

    // Кнопки/ссылки
    private final By loginButton = By.xpath(".//button[contains(text(),'Войти')]");
    private final By registerLink = By.xpath(".//a[contains(text(),'Зарегистрироваться')]");
    private final By forgotPasswordLink = By.xpath(".//a[contains(text(),'Восстановить пароль')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Дождаться загрузки страницы входа")
    public void waitForPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton));
    }

    @Step("Ввести email: {email}")
    public void setEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
    }

    @Step("Ввести пароль")
    public void setPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
    }

    @Step("Нажать кнопку 'Войти'")
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Войти пользователем (email + пароль)")
    public void login(String email, String password) {
        waitForPage();
        setEmail(email);
        setPassword(password);
        clickLogin();
    }

    @Step("Перейти на страницу регистрации по ссылке 'Зарегистрироваться'")
    public void clickRegisterLink() {
        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
    }

    @Step("Перейти на страницу восстановления пароля по ссылке 'Восстановить пароль'")
    public void clickForgotPasswordLink() {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink)).click();
    }
}
