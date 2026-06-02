package pages;

import Utility.Helper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ContentLanguageSelection extends Helper {

    public ContentLanguageSelection(WebDriver driver) {
        super(driver);
    }

    @FindBy (xpath = "//h3[text()='Select Your Content Language']")
    WebElement Cdpheader;

    @FindBy (xpath = "//div[text()='Tamil']")
    WebElement TamilLanguage;

    @FindBy (xpath = "//div[text()='Telugu']")
    WebElement TeluguLanguage;

    @FindBy (xpath = "//div[text()='Malayalam']")
    WebElement MalayalamLanguage;

    @FindBy (xpath = "//div[text()='Kannada']")
    WebElement KannadaLanguage;

    @FindBy (xpath = "//div[text()='Hindi']")
    WebElement HindiLanguage;

    @FindBy (xpath = "//div[text()='Bengali']")
    WebElement BengaliLanguage;

    @FindBy (xpath = "//div[text()='Marathi']")
    WebElement MarathiLanguage;

    @FindBy (xpath = "//div[text()='English']")
    WebElement EnglishLanguage;

    @FindBy (xpath= "//button[text()='Done']")
    WebElement doneButton;

    @FindBy (xpath = "//h3[text()='Please Select At least One Language']")
    WebElement ErrorMsg;

    public void clickLanguage(String... languages){
        waitForElementToBeVisible(5,Cdpheader);
            for (String language : languages) {
                String capitalizedLanguage = language.substring(0, 1).toUpperCase() + language.substring(1).toLowerCase();
                WebElement lang = driver.findElement(By.xpath("//div[text()= '" + capitalizedLanguage + "']"));
                lang.click();
            }

    }

    public void clickDoneBtn(){
        doneButton.click();
//        if (!ErrorMsg.isDisplayed()){
//            System.out.println("Home page");
//        }
//        else {
//            System.out.println("Error msg" +ErrorMsg.getText());
//        }
    }

    public void selectAllLanguages(String all) {
        if (Cdpheader.isDisplayed()) {
            if (all.equalsIgnoreCase("SelectAll")) {
                TamilLanguage.click();
                TeluguLanguage.click();
                MalayalamLanguage.click();
                KannadaLanguage.click();
                HindiLanguage.click();
                BengaliLanguage.click();
                MarathiLanguage.click();
                EnglishLanguage.click();
            }
        }
    }

}
