package praktikum.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public class WebDriverFactory {

    /**
     * Инстанс-метод, чтобы работало как у тебя:
     * driver = new WebDriverFactory().createDriver();
     */
    public WebDriver createDriver() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        WebDriver driver;

        switch (browser) {
            case "firefox":
                driver = createFirefoxDriver(headless);
                break;
            case "chrome":
            default:
                driver = createChromeDriver(headless);
                break;
        }

        // Таймауты: implicit = 0 (чтобы не ломал явные ожидания)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));

        return driver;
    }

    /**
     * Опционально: если где-то удобно дергать статически.
     * Можно не использовать, но пусть будет.
     */
    public static WebDriver createWebDriver() {
        return new WebDriverFactory().createDriver();
    }

    private WebDriver createChromeDriver(boolean headless) {
        ChromeOptions options = new ChromeOptions();

        // ✅ Главное: игнорируем проблему сертификата (NET::ERR_CERT_AUTHORITY_INVALID)
        options.setAcceptInsecureCerts(true);
        options.addArguments("--ignore-certificate-errors");
        options.addArguments("--allow-insecure-localhost");

        // Для стабильности
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-notifications");

        // Иногда нужно на новых версиях Chrome/Driver
        options.addArguments("--remote-allow-origins=*");

        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }

        return new ChromeDriver(options);
    }

    private WebDriver createFirefoxDriver(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();

        // Аналогично для Firefox — принимаем невалидные сертификаты
        options.setAcceptInsecureCerts(true);

        if (headless) {
            options.addArguments("-headless");
        }

        return new FirefoxDriver(options);
    }
}
