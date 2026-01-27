package praktikum.base;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import praktikum.driver.WebDriverFactory;

public class BaseUiTest {

    protected WebDriver driver;

    @Before
    public void setUp() {
        driver = new WebDriverFactory().createDriver();
        driver.manage().window().setSize(new Dimension(1920, 1080));

    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
