package com.automationtest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By userFld = By.id("user-name");
    private By passFld = By.id("password");
    private By loginBtn = By.id("login-button");
    private By errorMsg = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) { 
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void login(String u, String p) {
        driver.findElement(userFld).sendKeys(u);
        driver.findElement(passFld).sendKeys(p);
        driver.findElement(loginBtn).click();
        wait.until(ExpectedConditions.urlContains("inventory.html"));
    }

    public void loginInvalid(String u, String p) {
        driver.findElement(userFld).sendKeys(u);
        driver.findElement(passFld).sendKeys(p);
        driver.findElement(loginBtn).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg)).getText();
    }

    public boolean isOnLoginPage() {
        return driver.getCurrentUrl().equals("https://www.saucedemo.com/") || 
               driver.getCurrentUrl().contains("saucedemo.com") && !driver.getCurrentUrl().contains("inventory");
    }
}