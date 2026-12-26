package com.wcag.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FormValidationPageObjects {
    protected WebDriver driver;
    WebElement label_username;
    WebElement input_username;
    WebElement label_password;
    WebElement input_password;
    WebElement button_login;

    public FormValidationPageObjects(WebDriver driver) {
        this.driver = driver;
        this.label_username = driver.findElement(By.cssSelector("#login > div:nth-child(1) > div > label"));
        this.input_username = driver.findElement(By.cssSelector("#username"));
        this.label_password = driver.findElement(By.cssSelector("#login > div:nth-child(2) > div > label"));
        this.input_password = driver.findElement(By.cssSelector("#password"));
        this.button_login = driver.findElement(By.cssSelector("#login > button"));
    }

    public String getUsernameForAttribute() {
        return label_username.getDomAttribute("for");
    }

    public String getUsernameInputId() {
        return input_username.getDomAttribute("id");
    }

    public String getPasswordForAttribute() {
        return label_password.getDomAttribute("for");
    }

    public String getPasswordInputId() {
        return input_password.getDomAttribute("id");
    }

    public void clickOnLoginButton() {
        button_login.click();
    }

    public WebElement getErrorMessage() {
        return driver.findElement(By.cssSelector("#flash"));
    }

    public String getErrorMessageText() {
        return getErrorMessage().getText();
    }

    public String getErrorMessageRoleAttribute() {
        return getErrorMessage().getDomAttribute("role");
    }

    public String getErrorMessageAriaLiveAttribute() {
        return getErrorMessage().getDomAttribute("aria-live");
    }
}
