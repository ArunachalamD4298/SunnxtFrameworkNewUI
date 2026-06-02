package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Utility.Helper;

public class Razorpay extends Helper {

	public Razorpay(WebDriver driver) {
		super(driver);
		this.waitForElementToBeVisible(15, razorpayHeader);
	}

	@FindBy (id = "submit-action")
	private WebElement secureANDcontinueBtn;

	@FindBy (xpath = "//div[text()='Keep card saved for future payments']")
	private WebElement razorpayHeader;

	@FindBy (xpath = "//button[text()='Success']")
	private WebElement successPayment;

	@FindBy (xpath = "//button[text()='Failure']")
	private WebElement failurePayment;

	public void handleSuccessPayment() {
		waitForElementToBeClickable(10, secureANDcontinueBtn);
		secureANDcontinueBtn.click();
		waitForElementToBeClickable(10, successPayment);
		successPayment.click();
	}

	/**
	 * Clicks through the dummy failure path of the Razorpay payment process.
	 */
	
	public void handleFailurePayment() {
		waitForElementToBeClickable(10, secureANDcontinueBtn);
		secureANDcontinueBtn.click();

		waitForElementToBeClickable(10, failurePayment);
		failurePayment.click();
	}
}
