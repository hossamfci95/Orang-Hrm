package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginPage extends BasePage {

    // ─── Locators ─────────────────────────────────────────────────────────────

    static By usernameInput = By.cssSelector("input[name='username']");

    static By passwordInput = By.cssSelector("input[name='password']");

    static By loginButton = By.xpath("//button[@type='submit']");

     public static By AdminButton = By.linkText("Admin");

    public LoginPage(WebDriver driver) {
        BasePage.driver = driver;
    }

    // ─── Actions ──────────────────────────────────────────────────────────────


    public  void enterUsername(String username) {
    driver.findElement(usernameInput).sendKeys(username);    }


    public  void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public  void clickLoginButton() {
        click(driver.findElement(loginButton));

    }

    public  void ClickAdmin() {
        click(driver.findElement(AdminButton));

    }
}
