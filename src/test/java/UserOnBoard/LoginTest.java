package UserOnBoard;

import baseClass.BaseFunction;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Utility.DataProviderClass;
import Utility.Helper;
import pages.ContentLanguageSelection;
import pages.Homepage;
import pages.LoginPage;

public class LoginTest extends BaseFunction {
	@BeforeMethod
	public void setupChrome(){
		setBrowser("chrome");
	}


	@Test(enabled = true)
	public void loginTestPositive() throws InterruptedException {
		ContentLanguageSelection cdp=new ContentLanguageSelection(driver);
		cdp.clickLanguage("tamil","telugu");
		cdp.clickDoneBtn();
		Homepage hp =new Homepage(driver);
		hp.navigateToLogin();
		LoginPage lp=new LoginPage(driver);
		lp.enterLoginId("9841595069");
		Thread.sleep(5000);
		lp.clickContinueBtn();
		lp.enterPassword("12345");
		lp.clickLoginBtn();
		if(lp.isDeviceLimitReachedDisplayed()) {
		lp.handleDeviceLimt();
		}
			Assert.assertTrue(lp.isLoginBtnEnabled(),"Error : Login Failed");
		
	}
	@Test(enabled = false, dataProvider = "invalidUser", dataProviderClass = DataProviderClass.class )
	public void invalidUserID(String username) throws InterruptedException {
		ContentLanguageSelection cdp=new ContentLanguageSelection(driver);
		cdp.clickLanguage("tamil","telugu");
		cdp.clickDoneBtn();
		Homepage hp =new Homepage(driver);
		hp.navigateToLogin();
		LoginPage lp=new LoginPage(driver);
		lp.enterLoginId(username);
		Thread.sleep(5000);
		lp.clickContinueBtn();
		// Use a single check to see which one is actually there
	    if (lp.isEmailErrorVisible()) {
	        Assert.assertTrue(true, "Email error displayed as expected");
	    } 
	    else if (lp.isMobileErrorVisible()) {
	        Assert.assertTrue(true, "Mobile error displayed as expected");
	    } 
	    else {
	        Assert.fail("Neither Email nor Mobile error message appeared!");
	    }
		
	}
	
	@Test(enabled = false )
	public void invalidPassword() throws InterruptedException {
		ContentLanguageSelection cdp=new ContentLanguageSelection(driver);
		cdp.clickLanguage("tamil","telugu");
		cdp.clickDoneBtn();
		Homepage hp =new Homepage(driver);
		hp.navigateToLogin();
		LoginPage lp=new LoginPage(driver);
		lp.enterLoginId("9841595069");
		Thread.sleep(5000);
		lp.clickContinueBtn();
		
		lp.enterPassword("1234");
		lp.clickLoginBtn();
		// Use a single check to see which one is actually there
	        Assert.assertTrue(lp.isPasswordErrorVisible(), "Password error displayed as expected");
	}
	@Test(enabled = false, dataProvider = "logindatas",dataProviderClass = DataProviderClass.class )
	public void loginTestFromExcel(String userId, String password) throws InterruptedException {
		ContentLanguageSelection cdp=new ContentLanguageSelection(driver);
		cdp.clickLanguage("tamil","telugu");
		cdp.clickDoneBtn();
		Homepage hp =new Homepage(driver);
		hp.navigateToLogin();
		LoginPage lp=new LoginPage(driver);
		lp.enterLoginId(userId);
		Thread.sleep(5000);
		lp.clickContinueBtn();
		lp.enterPassword(password);
		lp.clickLoginBtn();
		Assert.assertTrue(lp.isLoginBtnEnabled(),"Error : Login Failed");
	}
}
