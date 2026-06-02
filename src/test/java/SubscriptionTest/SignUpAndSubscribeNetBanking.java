package SubscriptionTest;

import org.testng.annotations.Test;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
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

public class SignUpAndSubscribeNetBanking extends BaseFunction {
	
	@BeforeMethod
	public void setupChrome(@Optional("chrome") String browsername){
		setBrowser(browsername);
	}
	
	@Test
	private void netBanking() {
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
		
		pp.payUsingNetBanking();
		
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
	}


