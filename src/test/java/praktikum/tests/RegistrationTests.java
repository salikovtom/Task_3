package praktikum.tests;

import io.qameta.allure.Description;
import org.junit.Assert;
import org.junit.Test;
import praktikum.base.BaseUiTest;
import praktikum.model.User;
import praktikum.pages.LoginPage;
import praktikum.pages.MainPage;
import praktikum.pages.RegisterPage;
import praktikum.steps.ApiSteps;

import java.util.UUID;

public class RegistrationTests extends BaseUiTest {

    private final ApiSteps apiSteps = new ApiSteps();

    @Test
    @Description("Регистрация: успешная регистрация пользователя")
    public void successfulRegistrationShouldWork() {
        String email = "user_" + UUID.randomUUID() + "@example.com";
        String password = "password123"; // >= 6
        String name = "Artem";

        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForPage();
        loginPage.clickRegisterLink();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.waitForPage();
        registerPage.register(name, email, password);

        // после успешной регистрации должна открыться страница входа
        LoginPage loginAfterRegistration = new LoginPage(driver);
        loginAfterRegistration.waitForPage();

        Assert.assertTrue("После регистрации должна открыться страница входа",
                driver.getCurrentUrl().contains("/login"));

        // cleanup: логинимся через API и удаляем пользователя
        String token = apiSteps.login(new User(email, password, name));
        apiSteps.deleteUser(token);
    }

    @Test
    @Description("Регистрация: ошибка при пароле меньше 6 символов")
    public void registrationWithShortPasswordShouldShowError() {
        String email = "user_" + UUID.randomUUID() + "@example.com";
        String password = "12345"; // < 6
        String name = "Artem";

        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForPage();
        loginPage.clickRegisterLink();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.waitForPage();
        registerPage.register(name, email, password);

        Assert.assertTrue("Должна отображаться ошибка 'Некорректный пароль'",
                registerPage.isPasswordErrorVisible());
    }
}
