package UserOnBoard;

import baseClass.BaseFunction;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ContentLanguageSelection;

public class CdpTest extends BaseFunction {

    @BeforeMethod
    public void setupChrome(){
        setBrowser("chrome");
    }

    @Test
    public void selectAllLanguage(){
        ContentLanguageSelection cdp=new ContentLanguageSelection(driver);
        cdp.selectAllLanguages("SelectAll");
        cdp.clickDoneBtn();
    }

    }


