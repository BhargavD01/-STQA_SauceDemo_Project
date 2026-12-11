package com.stqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    // Locators
    private By cartTitle = By.className("title");
    private By cartItem = By.className("cart_item");
    private By checkoutButton = By.id("checkout");
    private By continueShoppingButton = By.id("continue-shopping");

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Open shopping cart
    public void openCart() {
        driver.findElement(By.className("shopping_cart_link")).click();
    }

    // Get cart page title
    public String getCartTitle() {
        return driver.findElement(cartTitle).getText();
    }

    // Check whether product exists in cart
    public boolean isProductPresent(String productName) {

        return driver.findElement(cartItem)
                .getText()
                .contains(productName);
    }

    // Get number of products in cart
    public int getCartItemCount() {
        return driver.findElements(cartItem).size();
    }

    // Remove product from cart
    public void removeProduct(String productName) {

        String productId = productName.toLowerCase()
                .replace(" ", "-");

        driver.findElement(
                By.id("remove-" + productId)
        ).click();
    }

    // Click checkout
    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

    // Continue shopping
    public void continueShopping() {
        driver.findElement(continueShoppingButton).click();
    }

}