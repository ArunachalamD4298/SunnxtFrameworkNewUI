package pages;

import Utility.Helper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Homepage extends Helper {

	public Homepage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//div[@class='relative group inline-block pointer-events-auto']")
	private WebElement profileIcon;

	@FindBy (xpath = "//span[text()='Log In']")
	private WebElement loginBtn;

	@FindBy (xpath = "//span[text()='Subscriptions']")
	private WebElement subscription;

	@FindBy(xpath = "//span[text()='Watchlist']")
	private WebElement watchlist;

	@FindBy (xpath = "//span[text()='Logout']")
	private WebElement logout;

	@FindBy (xpath = "//span[text()='My Account']")
	private WebElement myAccount;

	public void navigateToLogin(){
		int attempts =0;
		while(attempts < 5){
			try {
				waitForElementToBeClickable(5,profileIcon);
				moveElement(profileIcon);
				break;
			} catch (Exception e) {
				System.out.println("Attempt " + (attempts + 1) + " failed. Retrying...");
			}
			attempts++;
		}
		loginBtn.click();
	}

	public void pageRedirection(String Tab){
		String captalizedTab = Tab.substring(0, 1).toUpperCase() + Tab.substring(1);
		WebElement tabName = driver.findElement(By.xpath("//span[text()='" + captalizedTab + "']"));
		tabName.click();
	}
	
	public void sideMenu(String menu) {
		
		int attempts =0;
		while(attempts < 5){
			try {
				waitForElementToBeClickable(5,profileIcon);
				moveElement(profileIcon);
				break;
			} catch (Exception e) {
				System.out.println("Attempt " + (attempts + 1) + " failed. Retrying...");
			}
		}
		
		if(menu.equalsIgnoreCase("subscriptions")) {
			waitForElementToBeClickable(3, subscription);
			subscription.click();
		}else if (menu.equalsIgnoreCase("My account")) {
			waitForElementToBeClickable(3, myAccount);
			myAccount.click();
		}else if(menu.equalsIgnoreCase("log out")) {
			waitForElementToBeClickable(3, loginBtn);
			loginBtn.click();
		}else if (menu.equalsIgnoreCase("watchlist")) {
			waitForElementToBeClickable(3, watchlist);
			watchlist.click();
		}
	}

	public void hoverProfileIcon() {
		int attempts =0;
		while(attempts < 5){
			try {
				waitForElementToBeClickable(5,profileIcon);
				moveElement(profileIcon);
				break;
			} catch (Exception e) {
				System.out.println("Attempt " + (attempts + 1) + " failed. Retrying...");
			}
		}
	}
}
