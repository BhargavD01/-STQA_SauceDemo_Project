package com.stqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By postalCode = By.id("postal-code");

    By continueButton = By.id("continue");
    By finishButton = By.id("finish");

    By successMessage = By.className("complete-header");

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Enter customer details
    public void enterCustomerDetails(String first, String last, String zip) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName))
                .sendKeys(first);

        driver.findElement(lastName).sendKeys(last);

        driver.findElement(postalCode).sendKeys(zip);
    }

    // Continue checkout
    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton))
                .click();
    }

    // Finish checkout
    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton))
                .click();
    }

    // Get successful order message
    public String getSuccessMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMessage)
        ).getText();
    }
}