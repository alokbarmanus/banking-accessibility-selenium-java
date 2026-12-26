package com.wcag.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class FocusManagementPageObjects {
    protected WebDriver driver;
    WebElement link_TheInternet;
    WebElement link_SkipToContent;
    WebElement label_username;
    WebElement input_username;
    WebElement label_password;
    WebElement input_password;
    WebElement button_login;
    WebElement link_ElementSelenium;
    WebElement link_SauceLabs;

    public FocusManagementPageObjects(WebDriver driver) {
        this.driver = driver;
        this.link_SkipToContent = driver.findElement(By.cssSelector("body > a.skip-link"));
        this.link_TheInternet = driver.findElement(By.cssSelector("body > a.home-link"));
        this.input_username = driver.findElement(By.cssSelector("#username"));
        this.input_password = driver.findElement(By.cssSelector("#password"));
        this.button_login = driver.findElement(By.cssSelector("#login > button"));
        this.link_ElementSelenium = driver.findElement(By.cssSelector("#page-footer > div > div > a:nth-child(1)"));
        this.link_SauceLabs = driver.findElement(By.cssSelector("#page-footer > div > div > a:nth-child(2)"));
    }

    private void tabAction() {
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.TAB).perform();
    }

    public boolean verifySkipToContentLinkFocused() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(link_SkipToContent);
    }

    public boolean verifyTheInternetLinkFocused() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(link_TheInternet);
    }

    public boolean verifyUsernameInputFieldFocused() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(input_username);
    }

    public boolean verifyPasswordInputFieldFocused() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(input_password);
    }

    public boolean verifyLoginButtonFocused() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(button_login);
    }

    public boolean verifyElementSeleniumLinkFocused() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(link_ElementSelenium);
    }

    public boolean verifySauceLabsLinkFocused() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(link_SauceLabs);
    }
}
