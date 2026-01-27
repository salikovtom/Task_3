package praktikum.steps;

import io.qameta.allure.Step;
import praktikum.pages.LoginPage;
import praktikum.pages.MainPage;

import org.openqa.selenium.WebDriver;

public class UiSteps {

    @Step("Открыть главную страницу и перейти на страницу входа")
    public void openLoginFromMain(WebDriver driver) {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginButton();
    }

    @Step("Выполнить вход пользователем")
    public void login(WebDriver driver, String email, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
    }
}
