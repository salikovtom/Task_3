package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Поля формы
    private final By nameInput = By.xpath(".//label[contains(text(),'Имя')]/following-sibling::input");
    private final By emailInput = By.xpath(".//label[contains(text(),'Email')]/following-sibling::input");
    private final By passwordInput = By.xpath(".//label[contains(text(),'Пароль')]/following-sibling::input");

    // Кнопки/ссылки
    private final By registerButton = By.xpath(".//button[contains(text(),'Зарегистрироваться')]");
    private final By loginLink = By.xpath(".//a[contains(text(),'Войти')]");

    // Ошибка пароля
    private final By passwordError = By.xpath(".//p[contains(@class,'input__error') and contains(text(),'Некорректный пароль')]");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Дождаться загрузки страницы регистрации")
    public void waitForPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(registerButton));
    }

    @Step("Ввести имя: {name}")
    public void setName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
    }

    @Step("Ввести email: {email}")
    public void setEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
    }

    @Step("Ввести пароль")
    public void setPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
    }

    @Step("Нажать кнопку 'Зарегистрироваться'")
    public void clickRegister() {
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
    }

    @Step("Зарегистрировать пользователя (имя + email + пароль)")
    public void register(String name, String email, String password) {
        waitForPage();
        setName(name);
        setEmail(email);
        setPassword(password);
        clickRegister();
    }

    @Step("Нажать ссылку 'Войти' в форме регистрации")
    public void clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    @Step("Проверить, что отображается ошибка 'Некорректный пароль'")
    public boolean isPasswordErrorVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError)).isDisplayed();
    }
}
