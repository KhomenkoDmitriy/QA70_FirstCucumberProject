package com.ilcarro.stepDefinitions;

import com.ilcarro.pages.HomePage;
import com.ilcarro.pages.LetCarWorkPages;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import static com.ilcarro.pages.BasePage.driver;

public class LetCarSteps {



    @And("User clicks on Let car work link")
    public void user_clicks_on_Let_car_work_link(){
        new HomePage(driver).clickOnLetCarWorkLink();
    }

    @And("User enters valid data for add a car")
    public void user_enters_valid_data_for_choose_a_car(){
        new LetCarWorkPages(driver)
                .enterCity("Tel Aviv")
                .enterMake("Germany")
                .enterModel("BMW")
                .enterYear("1")
                .inputFuel("Petrol")
                .inputGear("Manual")
                .inputWD("FWD")
                .enterDoors("2")
                .enterSeats("4")
                .enterCarClass("Luxe")
                .enterCarRegistrationNumber("245542")
                .enterPrice("50")
                .uploadFile("C:/Users/Familien Khomenko/Downloads/bmw.jpeg")
                .submitButton()
                ;
    }

    @Then("User verifies is Submitted")
    public void user_verifies_is_Submitted(){
        new LetCarWorkPages(driver).isTextPresent("Best solution for rent your car when you are on holiday");
    }
}
