package com.orangehrm.tests;

import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.AdminPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class AdminTest {

    private WebDriver driver;
    private LoginPage loginPage;
    private AdminPage adminPage;

    private int recordsNumber;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Initialize Page Objects
        loginPage = new LoginPage(driver);
        adminPage = new AdminPage(driver);

        // Login
        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLoginButton();

        // Navigate to Admin
        loginPage.click(driver.findElement(LoginPage.AdminButton));


        // Get initial records count
        String recordsLabel = adminPage.getRecordsFoundText();
        recordsNumber = adminPage.toNumber(recordsLabel);
    }

    @Test
    public void addUser() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        adminPage.clickAddUser();
        adminPage.selectNewUserRole("ESS");
        adminPage.typeEmployeeName("h");
        adminPage.selectNewUserStatus("Enabled");
        adminPage.typeNewUsername("Hossam2026");
        adminPage.typeNewPassword("hossam@1234!");
        adminPage.typeConfirmPassword("hossam@1234!");
        adminPage.clickSaveUser();

        int newRecordsNumber = adminPage.toNumber(adminPage.getRecordsFoundText());

        Assert.assertEquals(newRecordsNumber, recordsNumber + 1);
    }

    @Test
    public void deleteUser() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        adminPage.clickDeleteOnFirstRow();
        adminPage.confirmDelete();

        int newRecordsNumber = adminPage.toNumber(adminPage.getRecordsFoundText());

        Assert.assertEquals(newRecordsNumber, recordsNumber - 1);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}