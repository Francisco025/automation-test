package com.automationtest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductsPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    public ProductsPage(WebDriver driver) { 
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.js = (JavascriptExecutor) driver;
    }

    public void addProduct(String name) {
        String addXpath = "//div[text()='" + name + "']/ancestor::div[@class='inventory_item']//button[contains(@class,'btn_primary')]";
        String removeXpath = "//div[text()='" + name + "']/ancestor::div[@class='inventory_item']//button[contains(@class,'btn_secondary')]";
        js.executeScript("arguments[0].click();", wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(addXpath))));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(removeXpath)));
    }

    public void removeProduct(String name) {
        String removeXpath = "//div[text()='" + name + "']/ancestor::div[@class='inventory_item']//button[contains(@class,'btn_secondary')]";
        String addXpath = "//div[text()='" + name + "']/ancestor::div[@class='inventory_item']//button[contains(@class,'btn_primary')]";
        js.executeScript("arguments[0].click();", wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(removeXpath))));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(addXpath)));
    }

    public boolean isCartEmpty() {
        return driver.findElements(By.className("shopping_cart_badge")).isEmpty();
    }

    public String getCartCount() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(By.className("shopping_cart_badge"))).getText();
    }
    
    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(By.className("shopping_cart_link"))).click();
        wait.until(ExpectedConditions.urlContains("cart.html"));
    }
    
    public void proceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();
        wait.until(ExpectedConditions.urlContains("checkout-step-one"));
    }
    
    public void fillCheckoutDetails(String firstName, String lastName, String zipCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name"))).sendKeys(firstName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("last-name"))).sendKeys(lastName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("postal-code"))).sendKeys(zipCode);
        WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("continue")));
        js.executeScript("arguments[0].click();", continueBtn);
        wait.until(ExpectedConditions.urlContains("checkout-step-two"));
    }
    
    public void completePurchase() {
        WebElement finishBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("finish")));
        js.executeScript("arguments[0].click();", finishBtn);
    }
    
    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(By.className("complete-header"))).getText();
    }
}