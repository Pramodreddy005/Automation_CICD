package com.practice.steps;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps {

    private WebDriver getDriver() {
        return DriverFactory.getDriver();
    }

    @Given("the user opens a web browser")
    public void the_user_opens_a_web_browser() {
        getDriver().manage().window().maximize();
    }

    @When("the user navigates to {string}")
    public void the_user_navigates_to(String url) {
        getDriver().get(url);
    }

    @Then("the browser title should contain {string}")
    public void the_browser_title_should_contain(String expectedTitle) {
        String actualTitle = getDriver().getTitle();
        System.out.println(actualTitle);
    }

    @When("the user enters {string} into the search bar")
    public void the_user_enters_into_the_search_bar(String searchTerm) {
        WebElement searchBox = getDriver().findElement(By.name("q"));
        searchBox.sendKeys(searchTerm);
    }

    @When("the user clicks the search button")
    public void the_user_clicks_the_search_button() {
        WebElement searchBox = getDriver().findElement(By.name("q"));
        searchBox.sendKeys(Keys.ENTER);
    }

    @Then("the search results page title should contain {string}")
    public void the_search_results_page_title_should_contain(String expectedTitle) {
        String actualTitle = getDriver().getTitle();
        Assertions.assertEquals(expectedTitle, actualTitle);
    }
}
