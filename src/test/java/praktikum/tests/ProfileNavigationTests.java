package praktikum.tests;

import io.qameta.allure.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import praktikum.base.BaseUiTest;
import praktikum.client.TestData;
import praktikum.model.User;
import praktikum.pages.LoginPage;
import praktikum.pages.MainPage;
import praktikum.pages.ProfilePage;
import praktikum.steps.ApiSteps;
import praktikum.steps.UiSteps;

import static org.junit.Assert.assertTrue;

public class ProfileNavigationTests extends BaseUiTest {

    private final ApiSteps apiSteps = new ApiSteps();
    private final UiSteps uiSteps = new UiSteps();

    private User user;
    private String accessToken;

    @Before
    public void setUpUser() {
        user = TestData.randomUser();
        accessToken = apiSteps.createUser(user);
    }

    @After
    public void tearDownUser() {
        if (accessToken != null && !accessToken.isBlank()) {
            apiSteps.deleteUser(accessToken);
        }
    }

    private void login() {
        uiSteps.openLoginFromMain(driver);
        uiSteps.login(driver, user.getEmail(), user.getPassword());
        new MainPage(driver).waitForOrderButton();
    }

    @Test
    @Description("Переход в личный кабинет по клику на 'Личный кабинет'")
    public void shouldOpenProfileByClickingPersonalAccount() {
        login();

        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccount();

        ProfilePage profilePage = new ProfilePage(driver);
        assertTrue("Должен открыться личный кабинет", profilePage.isProfileOpened());
    }

    @Test
    @Description("Переход из личного кабинета в конструктор по клику 'Конструктор'")
    public void shouldGoFromProfileToConstructorByConstructorButton() {
        login();

        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccount();

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickConstructor();

        new MainPage(driver).waitForConstructorLoaded();
        assertTrue("Должна открыться главная страница", driver.getCurrentUrl().startsWith(MainPage.URL));
    }

    @Test
    @Description("Переход из личного кабинета в конструктор по клику на логотип Stellar Burgers")
    public void shouldGoFromProfileToConstructorByLogo() {
        login();

        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccount();

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickLogo();

        new MainPage(driver).waitForConstructorLoaded();
        assertTrue("Должна открыться главная страница", driver.getCurrentUrl().startsWith(MainPage.URL));
    }

    @Test
    @Description("Выход из аккаунта по кнопке 'Выйти' в личном кабинете")
    public void shouldLogoutFromProfile() {
        login();

        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccount();

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickLogout();

        new LoginPage(driver).waitForPage();
        assertTrue("После выхода должна открыться страница входа", driver.getCurrentUrl().contains("/login"));
    }
}
