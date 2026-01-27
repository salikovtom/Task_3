package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class MainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public static final String URL = "https://stellarburgers.education-services.ru/";

    // ---------------- Локаторы ----------------

    // Кнопка "Оформить заказ" — появляется после логина
    private final By makeOrderButton =
            By.xpath("//button[contains(.,'Оформить заказ')]");

    // Кнопка "Войти в аккаунт" — видна на главной, если пользователь не залогинен
    private final By loginButtonOnMain =
            By.xpath("//button[contains(.,'Войти в аккаунт')]");

    // "Личный кабинет"
    private final By personalAccountByHrefExact = By.cssSelector("a[href='/account']");
    private final By personalAccountByHrefStarts = By.cssSelector("a[href^='/account']");

    // Запасные варианты
    private final By personalAccountByTextRu = By.xpath(
            "//a[.//p[normalize-space()='Личный кабинет']]"
    );
    private final By personalAccountByTextEn = By.xpath(
            "//a[.//p[normalize-space()='Personal Account']]"
    );

    // Навигация: "Конструктор" и лого
    private final By constructorButton =
            By.xpath("//p[contains(.,'Конструктор')");
    private final By logo = By.cssSelector("a[href='/']");

    // ---------------- Вкладки конструктора ----------------
    // Важно кликать по контейнеру tab, а не по span
    private final By bunsTab =
            By.xpath("//span[normalize-space()='Булки' or normalize-space()='Buns']/ancestor::div[contains(@class,'tab_tab')][1]");
    private final By saucesTab =
            By.xpath("//span[normalize-space()='Соусы' or normalize-space()='Sauces']/ancestor::div[contains(@class,'tab_tab')][1]");
    private final By fillingsTab =
            By.xpath("//span[normalize-space()='Начинки' or normalize-space()='Fillings']/ancestor::div[contains(@class,'tab_tab')][1]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ---------------- Действия ----------------

    @Step("Открыть главную страницу")
    public void open() {
        driver.get(URL);
        waitForConstructorLoaded();
    }

    @Step("Ждём, пока главная страница (конструктор) прогрузится")
    public void waitForConstructorLoaded() {
        // вкладки конструктора как признак того, что контент страницы есть
        wait.until(ExpectedConditions.visibilityOfElementLocated(bunsTab));

        // справа должна появиться одна из кнопок (зависит от авторизации)
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(loginButtonOnMain),
                ExpectedConditions.visibilityOfElementLocated(makeOrderButton)
        ));
    }

    @Step("Ждём появления кнопки на главной (Войти / Оформить заказ)")
    public void waitForOrderButton() {
        waitForConstructorLoaded();
    }

    // ---------------- Методы для ConstructorTabsTests ----------------

    @Step("Перейти на вкладку 'Булки'")
    public void goToBuns() {
        waitForConstructorLoaded();
        safeClick(bunsTab);
        waitForTabActive(bunsTab);
    }

    @Step("Проверить, что вкладка 'Булки' активна")
    public boolean isBunsVisible() {
        return isTabActive(bunsTab);
    }

    @Step("Перейти на вкладку 'Соусы'")
    public void goToSauces() {
        waitForConstructorLoaded();
        safeClick(saucesTab);
        waitForTabActive(saucesTab);
    }

    @Step("Проверить, что вкладка 'Соусы' активна")
    public boolean isSaucesVisible() {
        return isTabActive(saucesTab);
    }

    @Step("Перейти на вкладку 'Начинки'")
    public void goToFillings() {
        waitForConstructorLoaded();
        safeClick(fillingsTab);
        waitForTabActive(fillingsTab);
    }

    @Step("Проверить, что вкладка 'Начинки' активна")
    public boolean isFillingsVisible() {
        return isTabActive(fillingsTab);
    }

    // ---------------- Остальные действия ----------------

    @Step("Нажать 'Личный кабинет' на главной")
    public void clickPersonalAccount() {
        waitForConstructorLoaded();
        safeClick(
                personalAccountByHrefExact,
                personalAccountByHrefStarts,
                personalAccountByTextRu,
                personalAccountByTextEn
        );
    }

    @Step("Нажать 'Войти в аккаунт' на главной")
    public void clickLoginButton() {
        waitForConstructorLoaded();
        safeClick(loginButtonOnMain);
    }

    @Step("Перейти в 'Конструктор' из шапки")
    public void clickConstructor() {
        safeClick(constructorButton);
    }

    @Step("Клик по лого (переход на главную)")
    public void clickLogo() {
        safeClick(logo);
    }

    // ---------------- Вспомогательные методы ----------------

    private void waitForTabActive(By tabLocator) {
        wait.until(ExpectedConditions.attributeContains(tabLocator, "class", "tab_tab_type_current"));
    }

    private boolean isTabActive(By tabLocator) {
        try {
            WebElement tab = wait.until(ExpectedConditions.presenceOfElementLocated(tabLocator));
            String clazz = tab.getAttribute("class");
            return clazz != null && clazz.contains("tab_tab_type_current");
        } catch (TimeoutException e) {
            return false;
        }
    }

    private void safeClick(By... locators) {
        WebElement element = findFirstPresent(locators);

        scrollTo(element);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
            element = findFirstPresent(locators);
            scrollTo(element);
            jsClick(element);
        }
    }

    private WebElement findFirstPresent(By... locators) {
        List<By> locatorList = Arrays.asList(locators);
        for (By locator : locatorList) {
            try {
                WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
                if (el != null && el.isDisplayed()) {
                    return el;
                }
            } catch (TimeoutException ignored) {
            }
        }
        throw new NoSuchElementException("Не найден ни один из локаторов: " + locatorList);
    }

    private void scrollTo(WebElement element) {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", element
            );
        } catch (Exception ignored) {
        }
    }

    private void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }
}
