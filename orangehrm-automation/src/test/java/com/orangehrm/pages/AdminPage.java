package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class AdminPage extends BasePage {

    private static final Pattern RECORDS_COUNT = Pattern.compile("\\((\\d+)\\)\\s*Records Found|(\\d+)\\s*Records Found");

    public AdminPage(WebDriver driver) {
        BasePage.driver = driver;
        PageFactory.initElements(driver, this);
    }


    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;
    @FindBy(xpath = "//div[contains(@class,'orangehrm-horizontal-padding')]//*[contains(normalize-space(), 'Records Found')]")
    private WebElement recordsFoundLabel;




    @FindBy(xpath = "//button[normalize-space()='Add']")
    private WebElement addUserButton;

    //Add user form

    @FindBy(xpath = "//h6[normalize-space()='Add User']")
    private WebElement addUserFormHeader;

    @FindBy(xpath = "//label[normalize-space()='User Role']/../..//div[@class='oxd-select-text-input']")
    private WebElement addUserRoleDropdown;

    @FindBy(xpath = "//label[normalize-space()='Employee Name']/../..//input[@placeholder='Type for hints...']")
    private WebElement addEmployeeNameInput;

    @FindBy(xpath = "//label[normalize-space()='Status']/../..//div[@class='oxd-select-text-input']")
    private WebElement addStatusDropdown;

    @FindBy(xpath = "//label[normalize-space()='Username']/../..//input[@class='oxd-input oxd-input--active']")
    private WebElement addUsernameInput;

    @FindBy(xpath = "//label[normalize-space()='Password']/../..//input[@type='password']")
    private WebElement addPasswordInput;

    @FindBy(xpath = "//label[normalize-space()='Confirm Password']/../..//input[@type='password']")
    private WebElement addConfirmPasswordInput;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveUserButton;

    //Delete
    @FindBy(xpath = "//button[normalize-space()='Delete']")
    private WebElement DeleteButton;

    @FindBy(xpath = "//button[normalize-space()='Yes, Delete']")
    private WebElement confirmDeleteButton;




    // ══════════════════════════════════════════════════
    //  A C T I O N S
    // ══════════════════════════════════════════════════



    public void enterUsername(String username) {
        type(usernameInput, username);

    }


    public void enterPassword(String password) {
        type(passwordInput, password);

    }


    public void clickLoginButton() {
        click(loginButton);
    }

    public String getRecordsFoundText() {
        return getText(recordsFoundLabel);
    }


    // ── Add User ──────────────────────────────────────

    public void clickAddUser() {
      BasePage.click(addUserButton);
    }

    public void selectNewUserRole(String role) {
        click(addUserRoleDropdown);
        driver.findElement(
            By.xpath("//div[@role='option']//span[normalize-space()='" + role + "']")
        ).click();

    }

    public void typeEmployeeName(String name) {
        type(addEmployeeNameInput, name);
        try {
            Thread.sleep(6000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        By autocompleteOption = By.xpath("//div[@role='option'][1]");
        try {
            driver.findElement(autocompleteOption).click();
        } catch (Exception e) {
        }
    }

    public void selectNewUserStatus(String status) {
        click(addStatusDropdown);
        driver.findElement(
            By.xpath("//div[@role='option']//span[normalize-space()='" + status + "']")
        ).click();

    }

    public void typeNewUsername(String username) {
        addUsernameInput.sendKeys(username);

    }

    public void typeNewPassword(String password) {
        addPasswordInput.sendKeys(password);

    }

    public void typeConfirmPassword(String password) {
        addConfirmPasswordInput.sendKeys(password);

    }

    public void clickSaveUser() {
        click(saveUserButton);

    }



    // ── Delete ────────────────────────────────────────

    public void clickDeleteOnFirstRow() {
        WebElement deleteBtn = driver.findElement(
            By.cssSelector(".oxd-table-body .oxd-table-card:nth-child(2) .bi-trash")
        );
        click(deleteBtn);

    }

    public void confirmDelete() {
        click(confirmDeleteButton);

    }
    public static int toNumber(String labelText) {
        Matcher m = RECORDS_COUNT.matcher(labelText);
        if (m.find()) {
            String n = m.group(1) != null ? m.group(1) : m.group(2);
            return Integer.parseInt(n);
        }
        throw new IllegalArgumentException("Could not parse records count from: " + labelText);
    }
}
