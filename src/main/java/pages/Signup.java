package pages;

import Utility.Helper;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Signup extends Helper {
    public Signup(WebDriver driver){
        super(driver);
    }

    private @FindBy (tagName = "h3")
    WebElement loginHeader;

    private @FindBy(name = "email")
    WebElement emailField;

    private @FindBy(xpath = "//button[text()='Continue']")
    WebElement continueBtn;

    private @FindBy(name = "newPassword")
    WebElement newPasswordField;

    private @FindBy (name = "confirmPassword")
    WebElement confirmPasswordField;

    private @FindBy (xpath = "//button[text()='Create Account']")
    WebElement createAccountBtn;

    private @FindBy (xpath = "//h3[text()='Almost done!']")
    WebElement demographicHeader;

    private @FindBy(xpath = "//button[text()='Save']")
    WebElement saveBtn;

    private @FindBy (xpath = "//div[@name='gender']")
    WebElement genderDropdown;

    private @FindBy (xpath = "//div[text()='Male']")
    WebElement maleDropdown;

    private @FindBy (xpath = "//div[text()='Female']")
    WebElement femaleDropdown;

    private @FindBy (xpath = "//div[text()='Others']")
    WebElement thirdGenderDropdown;

    private  @FindBy (xpath = "//div[@name='age']")
    WebElement ageDropdown;

    private @FindBy(xpath = "//div[text()='18 - 24 Years']")
    WebElement age18to24;

    private @FindBy(xpath = "//div[text()='25 - 34 Years']")
    WebElement age25to34;

    private @FindBy(xpath = "//div[text()='35 - 44 Years']")
    WebElement age35to44;

    private @FindBy(xpath = "//div[text()='45 - 60 Years']")
    WebElement age45to60;

    private @FindBy(xpath = "//div[text()='60+ Years']")
    WebElement age60AndAbove;

    private @FindBy(name = "password")
    WebElement passwordField;

    private @FindBy(xpath = "//span[text()='Enter your password to continue']")
    WebElement passwordHeader;

    private @FindBy(xpath ="//span[text()='Password must match in both fields']")
    WebElement incorrectPasswordError;
    
    @FindBy (xpath = "//label[text()='Data Protection Notice']")
    private WebElement gdpr;

    public boolean isContinueBtnEnabled() {
        return continueBtn.isEnabled();
    }

    public boolean incorrectPasswordErrorDisplayed(){
      return incorrectPasswordError.isDisplayed();
    }

    public String incorrectPasswordErrorMsg(){
        return incorrectPasswordError.getText();
    }

    public boolean isCreateAccountBtnEnabled() {
        waitForElementToBeVisible(5,createAccountBtn);
        return createAccountBtn.isEnabled();
    }

    public boolean isPasswordHeaderTextDisplayed(){
        return  passwordHeader.isDisplayed();

    }

    public String isPasswordHeaderText(){
        return  passwordHeader.getText();

    }

    public boolean isCreateAccountBtnDisplayed() {
        return createAccountBtn.isDisplayed();
    }
public boolean isDemographicHeaderDisplayed(){
        return demographicHeader.isDisplayed();
}

    public boolean isSaveBtnEnabled() {
        waitForElementToBeVisible(5,saveBtn);
        return saveBtn.isEnabled();
    }

    public void enterLoginId(String loginid){
        waitForElementToBeClickable(3,emailField);
        try {
            implicitWait(5);
            emailField.sendKeys(loginid);
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
        if (isContinueBtnEnabled()) {
            waitForElementToBeClickable(5,emailField);
            continueBtn.click();
        }
    }

    public void enterNewPassword(String newpassword) {
        waitForElementToBeClickable(3,newPasswordField);

        if (!newpassword.isEmpty()) {
            newPasswordField.sendKeys(newpassword);
        }else if (newpassword.isEmpty()) {
            // For empty password scenarios, we just wait to make sure the page loaded
           waitForElementToBeVisible(5,newPasswordField);
            System.out.println("Skipping typing: Testing empty password scenario.");
        }
    }

    public void enterConfirmPassword(String confirmpassword){
        waitForElementToBeClickable(3,confirmPasswordField);

        if (!confirmpassword.isEmpty()) {
            confirmPasswordField.sendKeys(confirmpassword);
        }else if (confirmpassword.isEmpty()) {
            // For empty password scenarios, we just wait to make sure the page loaded
            waitForElementToBeVisible(5,newPasswordField);
            System.out.println("Skipping typing: Testing empty password scenario.");
        }
        try {
            if (gdpr.isDisplayed()) {
                waitForElementToBeClickable(5, gdpr);
                gdpr.click();
            }
        } catch (NoSuchElementException e) {
            System.out.println("GDPR radio button not present");
        }

        createAccountBtn.click();
        
    }

    public void selectGender(String gender){
        waitForElementToBeClickable(20,genderDropdown);
        if (!saveBtn.isEnabled()) {
            if (gender.equalsIgnoreCase("male")) {
                genderDropdown.click();
                maleDropdown.click();
            } else if (gender.equalsIgnoreCase("female")) {
                genderDropdown.click();
                femaleDropdown.click();
            } else if (gender.equalsIgnoreCase("others")) {
                genderDropdown.click();
                thirdGenderDropdown.click();
            } else {
                System.out.println("Given gender isn't listed ");
            }
        }else {
            System.out.println("Select the gender");
        }
    }

    public void selectAge(int age){
        waitForElementToBeClickable(3,ageDropdown);

        ageDropdown.click();

        if(age>=18 && age<=24) {
            age18to24.click();
        }
        else if (age>=25 && age<=34) {
            age25to34.click();
        }
        else if (age>=35 && age<=44) {
            age35to44.click();
        }
        else if (age>=45 && age<60) {
            age45to60.click();
        }
        else if (age>=60 && age<=100) {
            age60AndAbove.click();
        }
        else {
            throw new IllegalStateException("Age isn't in the range");
        }
        saveBtn.click();
    }
    
    public void clickGdpr() {
    	waitForElementToBeClickable(5, gdpr);
    	gdpr.click();
    }
}
