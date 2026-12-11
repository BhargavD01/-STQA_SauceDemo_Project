package com.stqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class InventoryPage {

    WebDriver driver;

    // Locators
    private By pageTitle = By.className("title");
    private By cartBadge = By.className("shopping_cart_badge");
    private By sortDropdown = By.className("product_sort_container");

    // Constructor
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    // Get inventory page title
    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    // Add product to cart
    public void addProductToCart(String productName) {

        String productId = productName.toLowerCase()
                .replace(" ", "-");

        By addButton = By.id("add-to-cart-" + productId);

        driver.findElement(addButton).click();
    }

    // Remove product from cart
    public void removeProductFromCart(String productName) {

        String productId = productName.toLowerCase()
                .replace(" ", "-");

        By removeButton = By.id("remove-" + productId);

        driver.findElement(removeButton).click();
    }

    // Get cart badge count
    public String getCartCount() {

        if (driver.findElements(cartBadge).isEmpty()) {
            return "0";
        }

        return driver.findElement(cartBadge).getText();
    }

    // Sort products
    public void sortProducts(String visibleText) {

        Select dropdown = new Select(
                driver.findElement(sortDropdown)
        );

        dropdown.selectByVisibleText(visibleText);
    }

}