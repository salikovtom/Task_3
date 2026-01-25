package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Элементы страницы профиля
    private final By profileHeader = By.xpath(".//a[contains(@href,'/account/profile')]");
    private final By logoutButton = By.xpath(".//button[contains(text(),'Выход')]");

    // Навигация
    private final By constructorLink = By.xpath(".//p[contains(text(),'Конструктор')]");
    private final By logo = By.xpath(".//div[contains(@class,'AppHeader_header__logo')]");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Дождаться загрузки личного кабинета")
    public void waitForPage() {
        // На странице ЛК точно есть кнопка "Выход"
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton));
    }

    @Step("Проверить, что открыт личный кабинет")
    public boolean isProfileOpened() {
        waitForPage();
        return driver.getCurrentUrl().contains("/account");
    }

    @Step("Нажать кнопку 'Выход' в личном кабинете")
    public void clickLogout() {
        waitForPage();
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }

    @Step("Перейти из личного кабинета в конструктор по кнопке 'Конструктор'")
    public void clickConstructor() {
        waitForPage();
        wait.until(ExpectedConditions.elementToBeClickable(constructorLink)).click();
    }

    @Step("Перейти из личного кабинета в конструктор по логотипу Stellar Burgers")
    public void clickLogo() {
        waitForPage();
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
    }
}
