package SubscriptionTest;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import baseClass.BaseFunction;
import pages.ContentLanguageSelection;
import pages.Homepage;
import pages.PaymentPage;
import pages.Razorpay;
import pages.Signup;
import pages.SubscriptionPageIndia;

public class SignUpAndSubscribe extends BaseFunction {

	@BeforeMethod
	public void setupChrome(@Optional("chrome") String browsername){
		setBrowser(browsername);
	}


	@Test(enabled = true)
	public void subscribe() {
		ContentLanguageSelection cdp=new ContentLanguageSelection(driver);
		cdp.clickLanguage("tamil","telugu");
		cdp.clickDoneBtn();
		Homepage hp =new Homepage(driver);
		hp.navigateToLogin();

		Signup sup=new Signup(driver);
		sup.enterLoginId(randomEmailGenerator());
		sup.enterNewPassword("A1234567");
		sup.enterConfirmPassword("A1234567");
		sup.selectGender("female");
		sup.selectAge(18);

		SubscriptionPageIndia spi = new SubscriptionPageIndia(driver);
		PaymentPage pp = spi.navigateToPaymentPage("premium");
		
		pp.payUsingCard();

		// Get the handle of the main window BEFORE opening the popup
		String originalWindow = driver.getWindowHandle();

		Razorpay rp =pp.completePayment(originalWindow);

		// Perform actions inside the popup
		rp.handleSuccessPayment();

		// --- 3. Switch Back and Verify ---
		// Switch focus back to the original window using your Helper method
		pp.switchToWindow(originalWindow);
		if(pp.isPaymentSuccessfulMsgShown()) {
			pp.clickProceedBtn();
		}
		
	}

	@Test (enabled = false)
	public void subscribeWithAdditionalPlan() {
		
		ContentLanguageSelection cdp=new ContentLanguageSelection(driver);
		cdp.clickLanguage("tamil","telugu");
		cdp.clickDoneBtn();
		Homepage hp =new Homepage(driver);
		hp.navigateToLogin();

		Signup sup=new Signup(driver);
		sup.enterLoginId(randomEmailGenerator());
		sup.enterNewPassword("A1234567");
		sup.enterConfirmPassword("A1234567");
		sup.selectGender("female");
		sup.selectAge(18);

		SubscriptionPageIndia spi = new SubscriptionPageIndia(driver);
		PaymentPage pp = spi.navigateToPaymentPage("lite");
		
		
		pp.payUsingCard();

		// Get the handle of the main window BEFORE opening the popup
		String originalWindow = driver.getWindowHandle();

		Razorpay rp =pp.completePayment(originalWindow);

		// Perform actions inside the popup
		rp.handleSuccessPayment();

		// --- 3. Switch Back and Verify ---
		// Switch focus back to the original window using your Helper method
		pp.switchToWindow(originalWindow);
		if(pp.isPaymentSuccessfulMsgShown()) {
			pp.clickProceedBtn();
		}
		
		hp.sideMenu("subscriptions");
		
		spi.upgradeAndUpcoming("saver");
		
		pp.payUsingCard();

		// Get the handle of the main window BEFORE opening the popup
		String originalWindow1 = driver.getWindowHandle();

		pp.completePayment(originalWindow1);

		// Perform actions inside the popup
		rp.handleSuccessPayment();

		// --- 3. Switch Back and Verify ---
		// Switch focus back to the original window using your Helper method
		pp.switchToWindow(originalWindow);
		if(pp.isPaymentSuccessfulMsgShown()) {
			pp.clickProceedBtn();
		}
		
	}

	}

