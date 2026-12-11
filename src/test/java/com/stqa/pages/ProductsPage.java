package com.stqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductsPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By pageTitle = By.className("title");
    By shoppingCart = By.className("shopping_cart_link");
    By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    By removeButton = By.id("remove-sauce-labs-backpack");

    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Get page title
    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    // Add product to cart
    public void addProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(removeButton));
    }

    // Remove product from cart
    public void removeProductFromCart() {
        wait.until(ExpectedConditions.elementToBeClickable(removeButton)).click();
    }

    // Open shopping cart
    public void openShoppingCart() {
        wait.until(ExpectedConditions.elementToBeClickable(shoppingCart)).click();

        wait.until(ExpectedConditions.urlContains("cart.html"));
    }

    // Verify product is added to cart
    public boolean isProductAddedToCart() {
        return driver.findElement(removeButton).isDisplayed();
    }

    // Sort products by price: Low to High
    public void sortPriceLowToHigh() {

        WebElement sortDropdown =
                driver.findElement(By.className("product_sort_container"));

        Select select = new Select(sortDropdown);

        select.selectByValue("lohi");
    }

    // Get product prices
    public List<Double> getProductPrices() {

        List<Double> prices = new ArrayList<>();

        List<WebElement> elements =
                driver.findElements(By.className("inventory_item_price"));

        for (WebElement element : elements) {

            String priceText = element.getText().replace("$", "");

            prices.add(Double.parseDouble(priceText));
        }

        return prices;
    }
}