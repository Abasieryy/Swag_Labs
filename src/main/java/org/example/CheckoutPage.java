package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {


    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By zipCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");

    private By successMessage = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void enterInformation(String fName, String lName, String zip) {
        findElement(firstNameField).sendKeys(fName);
        findElement(lastNameField).sendKeys(lName);
        findElement(zipCodeField).sendKeys(zip);
    }

    public void clickContinue() {
        findElement(continueButton).click();
    }

    public void clickFinish() {
        findElement(finishButton).click();
    }

    public String getSuccessMessage() {
        return findElement(successMessage).getText();
    }
}