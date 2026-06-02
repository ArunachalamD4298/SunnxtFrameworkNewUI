package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utility.Helper;

public class PaymentPage extends Helper {
	public PaymentPage(WebDriver driver) {
		super(driver);
		// THE KEY CHANGE IS HERE: Wait for a reliable element on this page.
		// If the page redirects back, this wait will fail and the test will stop with a clear error.
		// Let's use the 'Pay by UPI' button as our checkpoint.
		this.waitForElementToBeVisible(15, payByUpiBtn); // Increased wait time to 15s for stability
	}
	

	@FindBy(xpath = "(//div[text()='Pay by UPI'])[1]")
	private WebElement payByUpiBtn;

	@FindBy (xpath ="(//div[text()='Credit / Debit / ATM Card'])[1]")
	private WebElement payByCardBtn;
	
	@FindBy (xpath = "(//div[text()='Net Banking'])[1]")
	private WebElement payByNetBanking;
	
	@FindBy (xpath = "//span[@class='text-base']")
	private List<WebElement> netBankingPatners;

	@FindBy(xpath = "(//span[text()='Choose State'])[1]")
	private WebElement billingState;

	@FindBy (xpath = "(//input[@placeholder='upi-id@bankname'])[1]")
	private WebElement enterUpi;

	@FindBy(xpath = "(//button[text()='Pay'])[1]")
	private WebElement payBtn;

	@FindBy (xpath = "(//span[text()='Show QR Code'])[1]")
	private WebElement showQRCode;

	@FindBy(xpath = "(//input[@placeholder='Enter 16 digit Card Number'])[1]")
	private WebElement enterCardNumber;

	@FindBy(xpath = "(//input[@placeholder='MM / YY'])[1]")
	private WebElement validTill;

	@FindBy (xpath = "(//input[@placeholder='CVV'])[1]")
	private WebElement cvv;

	@FindBy(xpath = "(//input[@placeholder='Name on Card'])[1]")
	private WebElement nameOnCard;

	@FindBy(xpath = "(//button[text()='Continue'])[1]")
	private WebElement continueBtn;

	@FindBy (xpath = "(//input[@placeholder='Apply Coupon'])[1]")
	private WebElement applyCoupon;

	@FindBy (xpath = "(//button[text()='Apply Code'])[1]")
	private WebElement applyCodeBtn;

	@FindBy (xpath = "(//p[text()='Enter a valid UPI ID'])[1]")
	private WebElement upiError;

	@FindBy (xpath = "//h1[text()='Your Payment is Successful!']")
	private WebElement paymentSuccessful;

	@FindBy (xpath = "//button[text()='Proceed']")
	private WebElement proceedBtn;

	@FindBy (xpath = "(//div[contains(@class,'custom-scrollbar')])[1]")
	private List <WebElement> stateList;

	@FindBy (xpath = "(//div[text()='Andaman and Nicobar Islands'])[1]")
	private WebElement andaman;

	

	public void payUsingCard() {
		waitForElementToBeClickable(3, payByCardBtn);
		billingState.click();
		andaman.click();
		payByCardBtn.click();
		waitForElementToBeClickable(3, enterCardNumber);
		enterCardNumber.sendKeys("5555555555554444");
		validTill.sendKeys("0355");
		cvv.sendKeys("123");
		nameOnCard.sendKeys("Arun");
	}

	public Razorpay completePayment(String originalWindowHandle) {
		waitForElementToBeClickable(5, continueBtn);
		continueBtn.click();
		switchToNewWindow(originalWindowHandle, 20);
		return new Razorpay(driver);
	}

	public Boolean isPaymentSuccessfulMsgShown() {
		waitForElementToBeVisible(5, paymentSuccessful);
		return	paymentSuccessful.isDisplayed();
	}

	public void clickProceedBtn() {
		waitForElementToBeClickable(5, proceedBtn);
		proceedBtn.click();
	}
	
	public Razorpay payUsingNetBanking() {
	    // 1. Click the main 'Net Banking' button to reveal the options
	    waitForElementToBeClickable(5, payByNetBanking);
	    payByNetBanking.click();
	    
	    // 2. Wait for at least one partner to be visible before proceeding
	    waitForElementToBeVisible(5, netBankingPatners.get(0));

	    //***** 3. THE FIX: Collect partner names using a more reliable method *****//
	    List<String> partnersCollection = new ArrayList<>();
	    for (WebElement netBankingPatner : netBankingPatners) {
	        // Use JavaScript to get the 'textContent' which is often more reliable than .getText()
	        String partnerName = (String) js.executeScript("return arguments[0].textContent;", netBankingPatner);
	        partnersCollection.add(partnerName.trim()); // .trim() removes any leading/trailing whitespace
	    }
			
	    // 4. Choose a random partner
	    int partnerIndex = 0; 
	    if (!partnersCollection.isEmpty()) {
	        partnerIndex = new Random().nextInt(partnersCollection.size());
	    }
	    
	    // 5. Get the text of the chosen partner from our reliable collection
	    String specificPartnerText = partnersCollection.get(partnerIndex);
	    System.out.println("Attempting to select partner: " + specificPartnerText);

	    // 6. Proceed with the click strategy from before
	    if (!specificPartnerText.isEmpty()) {
	        String partnerXPath = "//span[normalize-space()='" + specificPartnerText + "']";
	        WebElement targetPartner = this.findElementByXpath(partnerXPath);

	        scrollIntoView(targetPartner); 
	        waitForElementToBeClickable(10, targetPartner); 
	        targetPartner.click(); 
	    }

	    return new Razorpay(driver);
	}

}
