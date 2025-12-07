package com.ilcarro.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "h1")
    WebElement homePageTitle;

    public HomePage isHomePageTitleDisplayed() {
        assert isElementDisplayed(homePageTitle);
        return this;
    }

    @FindBy(xpath = "//a[.='Log in']")
    WebElement loginLink;

    public LoginPages clickOnLoginLink() {
        click(loginLink);
        return new LoginPages(driver);
    }

    @FindBy(xpath = "//a[normalize-space()='Let car work']")
    WebElement letCarWorkLink;

    public LetCarWorkPages clickOnLetCarWorkLink() {
        click(letCarWorkLink);
        return new LetCarWorkPages(driver);
    }

}
