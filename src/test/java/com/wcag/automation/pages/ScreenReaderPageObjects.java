package com.wcag.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ScreenReaderPageObjects {
    WebDriver driver;
    WebElement language;
    WebElement link_TheInternet;
    WebElement heading_AccessibilityIssues;
    WebElement link_ShowTheFixedPage;
    WebElement image_NoName;
    WebElement input_Search;
    WebElement dropdown_SizeSelect;
    WebElement button_IconButton;
    WebElement link_IconHomeLink;
    WebElement button_ADivActingAsAButton;
    WebElement link_ElementSelenium;
    WebElement link_SauceLabs;

    public ScreenReaderPageObjects(WebDriver driver) {
        this.driver = driver;
        this.language = driver.findElement(By.tagName("html"));
        this.link_TheInternet = driver.findElement(By.cssSelector("body > a.home-link"));
        this.heading_AccessibilityIssues = driver.findElement(By.cssSelector("#content > div > h3"));
        this.link_ShowTheFixedPage = driver.findElement(By.cssSelector("#mode > a"));
        this.image_NoName = driver.findElement(By.cssSelector("#profile-image"));
        this.input_Search = driver.findElement(By.cssSelector("#search-input"));
        this.dropdown_SizeSelect = driver.findElement(By.cssSelector("#size-select"));
        this.button_IconButton = driver.findElement(By.cssSelector("#icon-button"));
        this.link_IconHomeLink = driver.findElement(By.cssSelector("#icon-link"));
        this.button_ADivActingAsAButton = driver.findElement(By.cssSelector("#bad-role"));
        this.link_ElementSelenium = driver.findElement(By.cssSelector("#page-footer > div > div > a:nth-child(1)"));
        this.link_SauceLabs = driver.findElement(By.cssSelector("#page-footer > div > div > a:nth-child(2)"));
    }

    public String getDomAttributeLanguage() {
        return language.getDomAttribute("lang");
    }

    public String verifyLinkText_TheInternet() {
        return link_TheInternet.getText();
    }

    public String verifyHeadingText_AccessibilityIssues() {
        return heading_AccessibilityIssues.getText();
    }

    public String verifyLinkText_ShowFixedPage() {
        return link_ShowTheFixedPage.getText();
    }

    public String verifyAlterTextInImage_NoName() {
        return image_NoName.getDomAttribute("alt");
    }

    public String verifyAriaLabel_InputSearch() {
        return input_Search.getDomAttribute("aria-label");
    }

    public String verifyAriaLabel_SizeSelectDropdown() {
        return dropdown_SizeSelect.getDomAttribute("aria-label");
    }

    public String verifyAriaLabel_IconButton() {
        return button_IconButton.getDomAttribute("aria-label");
    }

    public String verifyAriaLabel_IconLink() {
        return link_IconHomeLink.getDomAttribute("aria-label");
    }

    public String verifyRole_DivButton() {
        return button_ADivActingAsAButton.getDomAttribute("role");
    }

    public String verifyLinkText_ElementSelenium() {
        return link_ElementSelenium.getText();
    }

    public String verifyLinkText_SauceLabs() {
        return link_SauceLabs.getText();
    }
}
