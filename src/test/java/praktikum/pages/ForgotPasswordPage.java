package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ForgotPasswordPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By restoreButton = By.xpath(".//button[contains(text(),'Восстановить')]");
    private final By loginLink = By.xpath(".//a[contains(text(),'Войти')]");

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Дождаться загрузки страницы восстановления пароля")
    public void waitForPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(restoreButton));
    }

    @Step("Нажать ссылку 'Войти' на странице восстановления пароля")
    public void clickLoginLink() {
        waitForPage();
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }
}
