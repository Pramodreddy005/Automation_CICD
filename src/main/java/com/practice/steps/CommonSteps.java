package com.practice.steps;

import org.openqa.selenium.WebDriver;
import com.practice.pages.SignInPage;
import com.practice.pages.SignUpPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.JsonUtils;

public class CommonSteps { 
    WebDriver driver;
    SignInPage signInPage;
    SignUpPage signupPage;

    public CommonSteps(){
        driver = DriverFactory.getDriver();
        signInPage = new SignInPage(driver);
        signupPage = new SignUpPage(driver);
    }

    @Then("user checks the login Functionality {string}")
    public void checkLoginFunctionality(String testCase){
        signInPage.checkLoginFunctionality(testCase);
    }

    @Then("user tests the SignUp Functionality {string}")
    public void checksignUpFunctionality(String testCase){
        signupPage.testsignUpfunctionality(testCase);
    }

    @Then("user tests the SignIn Functionality {string}")
    public void checkSignInFunctionality(String testCase){
        signInPage.checkLoginFunctionality(testCase);
    }

    @When("the user navigates to url {string}")
    public void the_user_navigates_to_url(String s) {
        driver.get(JsonUtils.getValueFromJson(s, "url"));
    }
}
