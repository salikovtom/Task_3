package praktikum.tests;

import io.qameta.allure.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import praktikum.base.BaseUiTest;
import praktikum.client.TestData;
import praktikum.model.User;
import praktikum.pages.ForgotPasswordPage;
import praktikum.pages.LoginPage;
import praktikum.pages.MainPage;
import praktikum.pages.RegisterPage;
import praktikum.steps.ApiSteps;
import praktikum.steps.UiSteps;

public class LoginTests extends BaseUiTest {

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

    @Test
    @Description("Вход: по кнопке 'Войти в аккаунт' на главной странице")
    public void loginViaMainPageLoginButton() {
        uiSteps.openLoginFromMain(driver);
        uiSteps.login(driver, user.getEmail(), user.getPassword());

        MainPage mainPage = new MainPage(driver);
        mainPage.waitForOrderButton(); // признак успешного входа
    }

    @Test
    @Description("Вход: через кнопку 'Личный кабинет' на главной странице")
    public void loginViaPersonalAccountButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickPersonalAccount(); // должно перекинуть на логин

        uiSteps.login(driver, user.getEmail(), user.getPassword());

        new MainPage(driver).waitForOrderButton();
    }

    @Test
    @Description("Вход: через кнопку 'Войти' в форме регистрации")
    public void loginViaRegisterFormLoginButton() {
        uiSteps.openLoginFromMain(driver);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForPage();
        loginPage.clickRegisterLink();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.waitForPage();
        registerPage.clickLoginLink();

        uiSteps.login(driver, user.getEmail(), user.getPassword());

        new MainPage(driver).waitForOrderButton();
    }

    @Test
    @Description("Вход: через кнопку 'Войти' в форме восстановления пароля")
    public void loginViaForgotPasswordFormLoginButton() {
        uiSteps.openLoginFromMain(driver);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForPage();
        loginPage.clickForgotPasswordLink();

        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.clickLoginLink();

        uiSteps.login(driver, user.getEmail(), user.getPassword());

        new MainPage(driver).waitForOrderButton();
    }
}
