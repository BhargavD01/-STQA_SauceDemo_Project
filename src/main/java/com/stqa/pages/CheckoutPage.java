package com.stqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    // Locators
    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By confirmationMessage = By.className("complete-header");

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // Enter customer information
    public void enterCustomerInformation(
            String first,
            String last,
            String postal
    ) {

        driver.findElement(firstName).sendKeys(first);
        driver.findElement(lastName).sendKeys(last);
        driver.findElement(postalCode).sendKeys(postal);

    }

    // Continue to order overview
    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    // Finish order
    public void finishOrder() {
        driver.findElement(finishButton).click();
    }

    // Get order confirmation message
    public String getConfirmationMessage() {
        return driver.findElement(confirmationMessage).getText();
    }

}