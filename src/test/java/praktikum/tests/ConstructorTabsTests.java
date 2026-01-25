package praktikum.tests;

import io.qameta.allure.Description;
import org.junit.Test;
import praktikum.base.BaseUiTest;
import praktikum.pages.MainPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTabsTests extends BaseUiTest {

    @Test
    @Description("Конструктор: переход к разделу 'Булки'")
    public void shouldOpenBunsSection() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        mainPage.goToBuns();

        assertTrue("Должна отображаться секция 'Булки'",
                mainPage.isBunsVisible());
    }

    @Test
    @Description("Конструктор: переход к разделу 'Соусы'")
    public void shouldOpenSaucesSection() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        // часто по умолчанию открыты "Булки", поэтому кликаем "Соусы"
        mainPage.goToSauces();

        assertTrue("Должна отображаться секция 'Соусы'",
                mainPage.isSaucesVisible());
    }

    @Test
    @Description("Конструктор: переход к разделу 'Начинки'")
    public void shouldOpenFillingsSection() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        mainPage.goToFillings();

        assertTrue("Должна отображаться секция 'Начинки'",
                mainPage.isFillingsVisible());
    }
}
