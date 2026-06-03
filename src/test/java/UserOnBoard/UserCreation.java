package UserOnBoard;

import baseClass.BaseFunction;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pages.ContentLanguageSelection;
import pages.Homepage;
import pages.Signup;

public class UserCreation extends BaseFunction {
	@Parameters({"browser"})
    @BeforeMethod
    public void setupChrome(@Optional("chrome") String browsername){
        setBrowser(browsername);
    }

    @Test(enabled = true, invocationCount = 3, threadPoolSize = 2)
    public void userCreationInternational() throws InterruptedException {
        ContentLanguageSelection cdp=new ContentLanguageSelection(driver);
        cdp.clickLanguage("tamil","telugu");
        cdp.clickDoneBtn();
        Homepage hp =new Homepage(driver);
        hp.navigateToLogin();

        Signup sup=new Signup(driver);
        sup.enterLoginId(randomEmailGenerator());
            sup.enterNewPassword("A1234567");
            sup.enterConfirmPassword("A1234567");
          //  sup.clickGdpr();
            
            sup.selectGender("female");
            sup.selectAge(18);
            Assert.assertTrue(sup.isDemographicHeaderDisplayed());
            System.out.println("User created");
            Thread.sleep(10000);            
            quitBrowser();
            System.out.println("browser closed");

    }
    
    @Test(enabled = false, invocationCount = 5)
    public void userCreationIndia() throws InterruptedException {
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
            Assert.assertTrue(sup.isDemographicHeaderDisplayed());

    }
    @Test(enabled = false)
    public void registredUserTest(){
        ContentLanguageSelection cdp=new ContentLanguageSelection(driver);
        cdp.clickLanguage("tamil","telugu");
        cdp.clickDoneBtn();
        Homepage hp =new Homepage(driver);
        hp.navigateToLogin();

        Signup sup=new Signup(driver);
        sup.enterLoginId("sunnxtq@gmail.com");
        String Expected_result = sup.isPasswordHeaderText();
        String Actual_result = "Enter your password to continue";
        Assert.assertEquals(Actual_result,Expected_result);
    }
    @Test(enabled = false)
    public void emptyEmailId(){
        ContentLanguageSelection cdp=new ContentLanguageSelection(driver);
        cdp.clickLanguage("tamil","telugu");
        cdp.clickDoneBtn();
        Homepage hp =new Homepage(driver);
        hp.navigateToLogin();

        Signup sup=new Signup(driver);
        sup.enterLoginId(" ");
        Assert.assertFalse(sup.isContinueBtnEnabled(),"Continue button should be disabled for empty email");
    }

    @Test(enabled = false)
    public void emptyPassword(){
        ContentLanguageSelection cdp=new ContentLanguageSelection(driver);
        cdp.clickLanguage("tamil","telugu");
        cdp.clickDoneBtn();
        Homepage hp =new Homepage(driver);
        hp.navigateToLogin();

        Signup sup=new Signup(driver);
        sup.enterLoginId(randomEmailGenerator());
        sup.enterNewPassword("A1234567");
        sup.enterConfirmPassword("A1234567");
        Assert.assertFalse(sup.isCreateAccountBtnEnabled(),"Create Account button should be disabled for empty password");
    }

    @Test(enabled = false)
    public void emptyDemographic(){
        ContentLanguageSelection cdp=new ContentLanguageSelection(driver);
        cdp.clickLanguage("tamil","telugu");
        cdp.clickDoneBtn();
        Homepage hp =new Homepage(driver);
        hp.navigateToLogin();

        Signup sup=new Signup(driver);
        sup.enterLoginId(randomEmailGenerator());
        sup.enterNewPassword("A1234567");
        sup.enterConfirmPassword("A1234567");
        sup.selectGender("");
        sup.selectAge(60);
        Assert.assertFalse(sup.isSaveBtnEnabled(),"Save button should be disabled for empty gender or age ");
    }

    @Test(enabled = false)
    public void incorrectPassword(){
        ContentLanguageSelection cdp=new ContentLanguageSelection(driver);
        cdp.clickLanguage("tamil","telugu");
        cdp.clickDoneBtn();
        Homepage hp =new Homepage(driver);
        hp.navigateToLogin();

        Signup sup=new Signup(driver);
        sup.enterLoginId(randomEmailGenerator());
        sup.enterNewPassword("A1234567");
        sup.enterConfirmPassword("1234567A");
        if(sup.incorrectPasswordErrorDisplayed()){
            Assert.assertEquals(sup.incorrectPasswordErrorMsg(),"Password must match in both fields");
        }
    }

}
