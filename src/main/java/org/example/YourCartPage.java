package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class YourCartPage extends BasePage {

    private By cartItems = By.className("cart_item");
    private By checkoutButton = By.id("checkout");
    private By continueShoppingButton = By.id("continue-shopping");

    public YourCartPage(WebDriver driver) {
        super(driver);
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public CheckoutPage clickCheckout() {
        findElement(checkoutButton).click();
        return new CheckoutPage(driver);
    }

    public HomePage clickContinueShopping() {
        findElement(continueShoppingButton).click();
        return new HomePage(driver);
    }
}
