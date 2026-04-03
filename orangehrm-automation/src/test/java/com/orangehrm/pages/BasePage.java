package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

/**
 * Base class for all Page Objects.
 * Provides common interaction methods and wraps driver access.
 */
public abstract class BasePage {

    public static WebDriver driver;

   

  
    



    // ─── Element interactions ─────────────────────────────────────────────────





    public static void type(WebElement element, String text) {
    element.sendKeys(text);
    }

    public static String getText(WebElement element) {
        return element.getText();
    }



    public boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEnabled(WebElement element) {
        try {
            return element.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }
    public static void click(WebElement element){
        element.click();
    }


}
