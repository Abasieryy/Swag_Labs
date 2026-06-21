package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By cartIcon = By.className("shopping_cart_link");
    private By inventoryItems = By.className("inventory_item");
    private By menuButton = By.id("react-burger-menu-btn");
    private By cartCount = By.className("shopping_cart_badge");
    private By cartButton = By.className("shopping_cart_link");
    private By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    private By addToCartButtonTwo = By.id("add-to-cart-sauce-labs-bolt-t-shirt");


    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isCartIconDisplayed() {
        return findElement(cartIcon).isDisplayed();
    }

    public int getInventoryItemCount() {
        return driver.findElements(inventoryItems).size();
    }

    public void openMenu() {
        findElement(menuButton).click();
    }

    public String getCartCount() {
        return driver.findElement(cartCount).getText();
    }

    public YourCartPage clickCartIcon() {
        driver.findElement(cartButton).click();
        return new YourCartPage(driver);
    }

    public void clickAddToCartButton() {
        driver.findElement(addToCartButton).click();
    }

    public void clickAddToCartButtonTwo() {
        driver.findElement(addToCartButtonTwo).click();
    }


}