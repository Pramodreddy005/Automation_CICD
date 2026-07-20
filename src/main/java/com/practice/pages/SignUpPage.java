package com.practice.pages;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.JsonUtils;

public class SignUpPage extends BasePage{

    WebDriver driver;

    @FindBy(xpath = "//input[@id='userName']")
    public WebElement userName;

    @FindBy(xpath = "//input[@id='firstName']")
    public WebElement firstName;

    @FindBy(xpath = "//input[@id='lastName']")
    public WebElement lastName;

    @FindBy(xpath = "//input[@id='password']")
    public WebElement password;

    @FindBy(xpath = "//input[@id='pass_confirmation']")
    public WebElement confirmPassword;

    @FindBy(xpath = "//span[normalize-space()='Male']")
    public WebElement genderMale;

    @FindBy(xpath = "//span[normalize-space()='Female']")
    public WebElement genderFemale;

    @FindBy(xpath = "//input[@id='emailAddress']")
    public WebElement email;

    @FindBy(xpath = "//input[@id='mobileNumber']")
    public WebElement mobileNumber;

    @FindBy(xpath = "//input[@id='dob']")
    public WebElement dob;

    @FindBy(xpath = "//textarea[@id='address']")
    public WebElement address;

    @FindBy(xpath = "//select[@id='securityQuestion']")
    public WebElement securityQuestion;

    @FindBy(xpath = "//input[@id='answer']")
    public WebElement answer;

    @FindBy(xpath = "//input[@name='Submit']")
    public WebElement submitButton;

    @FindBy(xpath = "//input[@name='Cancel']")
    public WebElement cancelButton;

    //Actions
    
    public void enterUserName(String name){
        filltextfields(userName, name);
    }
    public void enterFirstName(String fName){
        filltextfields(firstName, fName);
    }
    public void enterLName(String lName){
        filltextfields(lastName, lName);
    }
    public void enterPassword(String pass){
        filltextfields(password, pass);
    }
    public void confPassword(String confPass){
        filltextfields(confirmPassword, confPass);
    }
    public void selectMaleButton(){
        clickElement(genderMale);
    }
    public void selectFemaleButton(){
        clickElement(genderFemale);
    }
    public void enterEmail(String emailadd){
        filltextfields(email, emailadd);
    }
    public void enterMobileNumber(String mobileNo){
        filltextfields(mobileNumber, mobileNo);
    }
    public void enterDOB(String dateOfBirth){
        filltextfields(dob, dateOfBirth);
    }
    public void enterAddress(String userAddress){
        filltextfields(address, userAddress);
    }
    public void fillSecurityQuestion(int idx){
        selectDropdownElementByIndex(securityQuestion, idx);
    }
    public void enterSecurityAnswer(String securityAns){
        filltextfields(securityQuestion, securityAns);
    }
    public void clickCancelButton(){
        clickElement(cancelButton);
    }
    public void clickSubmitButton(){
        clickElement(submitButton);
    }

     public SignUpPage(WebDriver driver){
        super(driver);
        this.driver=driver;
    }

    public void testsignUpfunctionality(String testCase) {
        clicksignUp();
        String randomLetters = new RandomStringUtils().nextAlphabetic(10);
        enterUserName(randomLetters);
        enterFirstName(JsonUtils.getValueFromJson(testCase,"firstName"));
        enterLName(JsonUtils.getValueFromJson(testCase,"lastName"));
        enterPassword(JsonUtils.getValueFromJson(testCase,"password"));
        confPassword(JsonUtils.getValueFromJson(testCase,"confirmPassword"));
        selectMaleButton();
        enterEmail(JsonUtils.getValueFromJson(testCase,"email"));
        enterMobileNumber(JsonUtils.getValueFromJson(testCase,"mobileNumber"));
        enterDOB(JsonUtils.getValueFromJson(testCase,"dob"));
        enterAddress(JsonUtils.getValueFromJson(testCase,"address"));
        fillSecurityQuestion(0);
        enterSecurityAnswer(JsonUtils.getValueFromJson(testCase,"securityAnswer"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", submitButton);
        clickSubmitButton();
    }
    

    

    




    





}
