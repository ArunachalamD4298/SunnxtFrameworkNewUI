package pages;

import Utility.Helper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends Helper {

	public LoginPage(WebDriver driver){
		super(driver);
	}

	private @FindBy(tagName = "h3")
	WebElement loginHeader;

	private @FindBy(name = "email")
	WebElement emailField;

	private @FindBy(xpath = "//button[text()='Continue']")
	WebElement continueBtn;

	private @FindBy(xpath = "//span[text()='Enter your password to continue']")
	WebElement passwordHeader;

	private @FindBy(name = "password")
	WebElement passwordField;

	private @FindBy(xpath = "//a[text()='Forgot Password?']")
	WebElement forgotPasswordBtn;

	private @FindBy (xpath = "//button[text()='Log In']")
	WebElement loginBtn;

	@FindBy(xpath = "//a[text()='Please Enter a valid 10-digit Mobile Number']")
	private WebElement invalidMobileNumber;

	@FindBy(xpath = "//a[text()='Please enter a valid Email ID']")
	private
	WebElement invalidMail;

	private @FindBy(xpath = "//span[text()=\"Incorrect password. Try again or use 'Forgot Password'\"]")
	WebElement incorrectPassword;

	private @FindBy(xpath = "//button[text()='Add Device']")
	WebElement addDeviceBtn;

	private @FindBy(xpath = "//h2[text()='Device Limit Reached']")
	WebElement deviceLimitReachedHeader;

	public boolean isDeviceLimitReachedDisplayed(){
		isElementVisible(5, deviceLimitReachedHeader);
		return deviceLimitReachedHeader.isDisplayed();
	}

	public boolean isContinueBtnEnabled() {
		return continueBtn.isEnabled();
	}

	public boolean isLoginBtnEnabled(){
		waitForElementToBeVisible(5, loginBtn);
		return loginBtn.isEnabled();
	}

	public boolean isInvalidMailDisplayed() {
		return invalidMail.isDisplayed();
	}
	
	public boolean isEmailErrorVisible() {
		return isElementVisible(5, invalidMail);
	}

	public boolean isMobileErrorVisible() {
		return isElementVisible(5, invalidMobileNumber);
	}
	
	public boolean isPasswordErrorVisible() {
		return isElementVisible(5,incorrectPassword );
	}

	public void enterLoginId(String loginid){
		waitForElementToBeClickable(3,emailField);
		try {
			emailField.sendKeys(loginid);
		}
		catch (Exception e) {
			throw new RuntimeException(e);
		}

	}

	public void clickContinueBtn(){
		if (isContinueBtnEnabled()) {
			continueBtn.click();
		}
	}



	public void enterPassword(String password){
		waitForElementToBeClickable(3,passwordField);
		passwordField.sendKeys(password);
	}
	public void clickLoginBtn(){
		waitForElementToBeClickable(5,loginBtn);
		loginBtn.click();
	}
	
	public void handleDeviceLimt() {
		if(isElementVisible(5, deviceLimitReachedHeader)){
			addDeviceBtn.click();
		}else {
			System.out.println("Device limit pop-up isn't shown");
		}
	}

}
