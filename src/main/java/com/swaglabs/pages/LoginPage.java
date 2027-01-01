
package com.swaglabs.pages;

import com.swaglabs.config.Config;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage =
            By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open login page")
    public LoginPage open() {
        driver.get(Config.BASE_URL);
        return this;
    }

    @Step("Log in as {user}")
    public ProductsPage loginAs(String user) {
        login(user, Config.PASSWORD);
        return new ProductsPage(driver);
    }

    @Step("Attempt login as {user} and read error")
    public String loginExpectingError(String user, String password) {
        login(user, password);
        return getErrorMessage();
    }

    @Step("Submit login credentials for {username}")
    public void login(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
    }

    @Step("Read login error message")
    public String getErrorMessage() {
        return text(errorMessage);
    }
}
