package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Utility.Helper;

public class SubscriptionPageIndia extends Helper {

	public SubscriptionPageIndia(WebDriver driver) {
		super(driver);
	}
	
	 // Define the locator for the element that's going stale.
    private By proceedButtonLocator = By.xpath("(//div[@class='flex flex-col items-center justify-end'])[1]");

	@FindBy(xpath = "//div[@class='relative group inline-block']")
	private WebElement subscriptionBtn;

	@FindBy(xpath = "(//div[@class='flex flex-col items-center justify-end'])[1]")
	private WebElement premiumPlan;

	@FindBy (xpath = "(//div[@class='flex flex-col items-center justify-end'])[2]")
	private WebElement saverPlan;

	@FindBy (xpath = "(//div[@class='flex flex-col items-center justify-end'])[3]")
	private WebElement litePlan;

	@FindBy (xpath = "//button[text()='Proceed']")
	private WebElement proccedBtn;
	
	@FindBy (xpath = "//p[text()='Active Plan - ']")
	private WebElement activePlan;
	
	@FindBy (xpath = "//button[text()='Manage Auto-Renewal']")
	private WebElement manageAutoRenewal;
	
	@FindBy (xpath = "//button[text()='Keep Subscription']")
	private WebElement keepSubscription;
	
	@FindBy (xpath = "//button[text()='Confirm Cancellation']")
	private WebElement cancelSubscription;
	
	@FindBy (xpath = "//div[text()='TAX INVOICE']")
	private WebElement taxInvoice;
	
	@FindBy (xpath = "//button[text()='View Invoice']")
	private WebElement viewInvoice;



	public PaymentPage navigateToPaymentPage(String plan) {
		waitForElementToBeClickable(5, subscriptionBtn);
		subscriptionBtn.click();
		if(plan.equalsIgnoreCase("premium")) {
			waitForElementToBeClickable(5, premiumPlan);
			premiumPlan.click();
		}else if(plan.equalsIgnoreCase("saver")) {
			waitForElementToBeClickable(10, saverPlan);
			saverPlan.click();
		}else if(plan.equalsIgnoreCase("lite")) {
			waitForElementToBeClickable(5, litePlan);

			litePlan.click();
		}else {
			System.out.println("Given plan it not listed");
		}
		 waitForElementToBeClickable(10, proceedButtonLocator);
		proccedBtn.click();

		// This is the magic. We now hand off control to the next page's object.
		// The constructor of PaymentPage will be responsible for verifying the page loaded.
		return new PaymentPage(driver);
	}
	
	public PaymentPage upgradeAndUpcoming(String plan) {
	
		if(plan.equalsIgnoreCase("premium")) {
			waitForElementToBeClickable(5, premiumPlan);
			premiumPlan.click();
		}else if(plan.equalsIgnoreCase("saver")) {
			waitForElementToBeClickable(5, saverPlan);

			saverPlan.click();
		}else if(plan.equalsIgnoreCase("lite")) {
			waitForElementToBeClickable(5, litePlan);

			litePlan.click();
		}else {
			System.out.println("Given plan it not listed");
		}
		waitForElementToBeClickable(10, proccedBtn);
		proccedBtn.click();

		// This is the magic. We now hand off control to the next page's object.
		// The constructor of PaymentPage will be responsible for verifying the page loaded.
		return new PaymentPage(driver);
	}
	
}
