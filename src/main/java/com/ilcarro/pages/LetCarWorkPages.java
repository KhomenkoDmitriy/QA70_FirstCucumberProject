package com.ilcarro.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LetCarWorkPages extends BasePage{
    public LetCarWorkPages(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "#city")
    WebElement chooseCity;

    public LetCarWorkPages enterCity(String city) {
        type(chooseCity,city);
        return this;
    }

    @FindBy(css = "input[name='manufacture']")
    WebElement manufacture;

    public LetCarWorkPages enterMake(String make) {
        type(manufacture,make);
        return this;
    }

    @FindBy(css = "input[name='model']")
    WebElement inputModel;

    public LetCarWorkPages enterModel(String model) {
        type(inputModel,model);
        return this;
    }

    @FindBy(css = "input[name='year']")
    WebElement duration;

    public LetCarWorkPages enterYear(String year) {
        type(duration,year);
        return this;
    }

    @FindBy(css = "select[name='fuel']")
    WebElement selectFuel;

    public LetCarWorkPages inputFuel(String fuel) {
        selectFuel.sendKeys(fuel);
        selectFuel.sendKeys(Keys.ENTER);
        return this;
    }

    @FindBy(css = "select[name='gear']")
    WebElement selectGear;

    public LetCarWorkPages inputGear(String gear) {
        selectGear.sendKeys(gear);
        selectGear.sendKeys(Keys.ENTER);
        return this;
    }

    @FindBy(css = "select[name='wheelsDrive']")
    WebElement wheelsDrive;

    public LetCarWorkPages inputWD(String wd) {
        wheelsDrive.sendKeys(wd);
        wheelsDrive.sendKeys(Keys.ENTER);
        return this;
    }

    @FindBy(css = "input[name='doors']")
    WebElement inputDoors;

    public LetCarWorkPages enterDoors(String doors) {
        type(inputDoors,doors);
        return this;
    }

    @FindBy(css = "input[name='seats']")
    WebElement inputSeats;

    public LetCarWorkPages enterSeats(String seats) {
        type(inputSeats,seats);
        return this;
    }

    @FindBy(css = "input[name='carClass']")
    WebElement inputCarClass;
    public LetCarWorkPages enterCarClass(String carClass) {
        type(inputCarClass,carClass);
        return this;
    }

    @FindBy(css = "input[name='serialNumber']")
    WebElement serialNumber;
    public LetCarWorkPages enterCarRegistrationNumber(String number) {
        type(serialNumber,number);
        return this;
    }

    @FindBy(xpath = "//input[@name='pricePerDay']")
    WebElement pricePerDay;

    public LetCarWorkPages enterPrice(String price) {
        type(pricePerDay,price);
        return this;
    }

    @FindBy(css = "#photo-file")
    WebElement uploadPicture;

    public LetCarWorkPages uploadFile(String path) {
        uploadPicture.sendKeys(path);
        return this;
    }

    @FindBy(css = "button[type='submit']")
    WebElement submitButton;

    public LetCarWorkPages submitButton() {
        click(submitButton);
        return this;
    }

    @FindBy(css = ".description")
    WebElement verifiesIisSubmitted;

    public LetCarWorkPages isTextPresent(String message) {
        assert verifiesIisSubmitted.getText().contains(message);
        return this;
    }



}
