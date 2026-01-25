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

    // ВАЖНО: тесты у тебя используют MainPage.URL -> делаем public
    public static final String URL = "https://stellarburgers.nomoreparties.site/";

    // ---------------- Локаторы (стараемся делать максимально стабильные) ----------------

    // Кнопка "Оформить заказ" — признак того, что главная/конструктор загрузились
    private final By makeOrderButton = By.xpath("//button[contains(.,'Оформить заказ') or contains(.,'Place order')]");

    // "Личный кабинет" — самый стабильный вариант: по href
    private final By personalAccountByHrefExact = By.cssSelector("a[href='/account']");
    private final By personalAccountByHrefStarts = By.cssSelector("a[href^='/account']");

    // Запасные варианты — по тексту (если верстка меняется)
    private final By personalAccountByTextRu = By.xpath(
            "//a[.//p[normalize-space()='Личный кабинет'] or contains(normalize-space(.),'Личный кабинет')]"
    );
    private final By personalAccountByTextEn = By.xpath(
            "//a[.//p[normalize-space()='Personal Account'] or contains(normalize-space(.),'Personal Account')]"
    );

    // Кнопка логина на главной
    private final By loginButtonOnMain = By.xpath("//button[contains(.,'Войти в аккаунт') or contains(.,'Sign in')]");

    // Навигация: "Конструктор" и лого
    private final By constructorButton = By.xpath("//p[contains(.,'Конструктор') or contains(.,'Constructor')]/ancestor::a[1]");
    private final By logo = By.cssSelector("a[href='/']");

    // ---------------- Вкладки конструктора ----------------
    // Важно кликать именно по контейнеру tab, а не по span
    private final By bunsTab = By.xpath("//span[normalize-space()='Булки' or normalize-space()='Buns']/ancestor::div[contains(@class,'tab_tab')][1]");
    private final By saucesTab = By.xpath("//span[normalize-space()='Соусы' or normalize-space()='Sauces']/ancestor::div[contains(@class,'tab_tab')][1]");
    private final By fillingsTab = By.xpath("//span[normalize-space()='Начинки' or normalize-space()='Fillings']/ancestor::div[contains(@class,'tab_tab')][1]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ---------------- Действия ----------------

    @Step("Открыть главную страницу")
    public void open() {
        driver.get(URL);
        waitForConstructorLoaded();
    }

    /**
     * Алиас под твои тесты: они вызывают waitForConstructorLoaded()
     * Здесь ждём "Оформить заказ" как признак загруженного конструктора.
     */
    @Step("Ждём, пока главная страница (конструктор) прогрузится")
    public void waitForConstructorLoaded() {
        waitForOrderButton();
    }

    @Step("Ждём появления кнопки 'Оформить заказ' (главная страница загрузилась)")
    public void waitForOrderButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(makeOrderButton));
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
        // Убедимся, что на главной всё прогружено (иначе шапка может быть ещё не готова)
        waitForConstructorLoaded();

        // Кликаем по самому стабильному набору локаторов: href -> запасные по тексту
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

    /**
     * Ждём, пока у таба появится признак активной вкладки
     * (в классах обычно есть подстрока 'tab_tab_type_current')
     */
    private void waitForTabActive(By tabLocator) {
        wait.until(ExpectedConditions.attributeContains(tabLocator, "class", "tab_tab_type_current"));
    }

    /**
     * Проверяем активность таба по class.
     * Это стабильнее, чем проверять заголовок секции, потому что заголовки всех секций могут быть в DOM одновременно.
     */
    private boolean isTabActive(By tabLocator) {
        try {
            WebElement tab = wait.until(ExpectedConditions.presenceOfElementLocated(tabLocator));
            String clazz = tab.getAttribute("class");
            return clazz != null && clazz.contains("tab_tab_type_current");
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Безопасный клик:
     * 1) ищем первый существующий элемент из набора локаторов
     * 2) скроллим к нему
     * 3) пытаемся кликнуть обычным кликом
     * 4) если мешает оверлей/перехват клика — кликаем через JS
     */
    private void safeClick(By... locators) {
        WebElement element = findFirstPresent(locators);

        // Скроллим к элементу (иногда в headless/маленьком окне без этого клика нет)
        scrollTo(element);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
            // Если клик перехватывается или элемент протух — пробуем заново найти и кликнуть через JS
            element = findFirstPresent(locators);
            scrollTo(element);
            jsClick(element);
        }
    }

    /**
     * Ищем первый отображаемый элемент среди переданных локаторов.
     * Если ни один не найден — падаем с понятным текстом.
     */
    private WebElement findFirstPresent(By... locators) {
        List<By> locatorList = Arrays.asList(locators);
        for (By locator : locatorList) {
            try {
                WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
                if (el != null && el.isDisplayed()) {
                    return el;
                }
            } catch (TimeoutException ignored) {
                // пробуем следующий локатор
            }
        }
        throw new NoSuchElementException("Не найден ни один из локаторов: " + locatorList);
    }

    private void scrollTo(WebElement element) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        } catch (Exception ignored) {
        }
    }

    private void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }
}
