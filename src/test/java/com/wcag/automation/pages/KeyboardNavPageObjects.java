package com.wcag.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class KeyboardNavPageObjects {

    protected WebDriver driver;

    WebElement link_TheInternet;
    WebElement link_SkipToContent;
    WebElement link_ShowTheFixedPage;
    WebElement input_Search;
    WebElement dropdown_SizeSelect;
    WebElement button_IconButton;
    WebElement link_IconHomeLink;
    WebElement button_ADivActingAsAButton;
    WebElement link_ElementSelenium;
    WebElement link_SauceLabs;

    public KeyboardNavPageObjects(WebDriver driver) {
        this.driver = driver;
        this.link_SkipToContent = driver.findElement(By.cssSelector("body > a.skip-link"));
        this.link_TheInternet = driver.findElement(By.cssSelector("body > a.home-link"));
        this.link_ShowTheFixedPage = driver.findElement(By.cssSelector("#mode > a"));
        this.input_Search = driver.findElement(By.cssSelector("#search-input"));
        this.dropdown_SizeSelect = driver.findElement(By.cssSelector("#size-select"));
        this.button_IconButton = driver.findElement(By.cssSelector("#icon-button"));
        this.link_IconHomeLink = driver.findElement(By.cssSelector("#icon-link"));
        this.button_ADivActingAsAButton = driver.findElement(By.cssSelector("#bad-role"));
        this.link_ElementSelenium = driver.findElement(By.cssSelector("#page-footer > div > div > a:nth-child(1)"));
        this.link_SauceLabs = driver.findElement(By.cssSelector("#page-footer > div > div > a:nth-child(2)"));
    }

    public void tabAction() {
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.TAB).perform();
    }

    public void shiftTabAction() {
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.SHIFT).sendKeys(Keys.TAB).keyUp(Keys.SHIFT).perform();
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

    public boolean verifyShowTheFixedPageLinkFocused() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(link_ShowTheFixedPage);
    }

    public boolean verifySearchInputFieldFocused() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(input_Search);
    }

    public boolean verifySizeSelectDropDownFocused() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(dropdown_SizeSelect);
    }

    public boolean verifyIconButtonFocused() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(button_IconButton);
    }

    public boolean verifyIconHomeLinkFocused() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(link_IconHomeLink);
    }

    public boolean verifyADivActingAsAButtonButtonFocused() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(button_ADivActingAsAButton);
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

    // click on Skip to content
    public void pressEnterOnSkipToContentLink() {
        tabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        focusedElement.equals(link_SkipToContent);
        link_SkipToContent.sendKeys(Keys.ENTER);
    }

    // Reverse tab to Sauce Labs Link
    public boolean verifyElementSeleniumLinkFocusedReverse() {
        shiftTabAction();
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(link_ElementSelenium);
    }
}
