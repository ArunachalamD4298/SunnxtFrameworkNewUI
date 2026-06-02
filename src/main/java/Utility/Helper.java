package Utility;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.sun.jna.platform.FileUtils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

public class Helper {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions act;
    protected JavascriptExecutor js;

    public Helper (WebDriver driver) {
        this.driver=driver;
        PageFactory.initElements(driver, this);
        
        // --- THE FIX IS THIS LINE ---
        // You must cast the WebDriver to a JavascriptExecutor to use it.
        this.js = (JavascriptExecutor) driver; 
    }

    public void implicitWait(int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    public void waitForElementToBeClickable(int seconds, WebElement locator) {
        wait=new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    

    // --- NEW OVERLOADED METHOD (ADD THIS) ---
    // This is the new method we will use to fix the stale element exception.
    public void waitForElementToBeClickable(int timeoutInSeconds, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    

    public void waitForElementToBeVisible(int seconds, WebElement element) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    

    // --- NEW OVERLOADED METHOD (ADD THIS) ---
    public void waitForElementToBeVisible(int timeoutInSeconds, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
	public boolean isElementVisible(int seconds, WebElement element) {
	    try {
	       waitForElementToBeVisible(seconds, element);
	        return true;
	    } catch (Exception e) { // catches TimeoutException, NoSuchElementException, etc.
	        return false;
	    }
	}
 
    
    
    public void waitForPresenceOfElement(int seconds, WebElement element){
        wait=new WebDriverWait(driver,Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.presenceOfElementLocated((By) element));
    }

    public void contextClick(WebElement target){
        act =new Actions(driver);
        act.contextClick(target);
    }

    public void moveElement (WebElement target){
        act =new Actions(driver);
        act.moveToElement(target).build().perform();
    }
    
    public String switchToNewWindow(String originalWindow, int timeoutInSeconds ) {
    	// Wait until the total number of windows becomes 2
    	wait=new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
    	wait.until(ExpectedConditions.numberOfWindowsToBe(2));
    	
        // Get the handles of all currently open windows
    	Set<String> allWindows = driver.getWindowHandles();
    	
    	// Find the handle of the new window by looking for one that is NOT the original handle
    	String windowPopUP = allWindows.stream()
    	.filter(handle ->!handle.equals(originalWindow))
    	.findFirst().orElseThrow(() -> new RuntimeException("Could not find a new window to switch to!"));
    	
    	driver.switchTo().window(windowPopUP);
    	System.out.println("Switched TO new window. Title: " + driver.getTitle());

        return windowPopUP; // Return the new handle in case it's needed
    }
    
    public void switchToWindow(String windowHandle) {
        driver.switchTo().window(windowHandle);
        System.out.println("Switched back to window with handle: " + windowHandle);
    
    }
    
//	public void scrollIntoView(WebElement element) {
//		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
//	}
	
	public WebElement findElementByXpath(String xpath) {
	    return driver.findElement(By.xpath(xpath));
	}

	/**
	 * Scrolls the specified element into the visible area of the browser window.
	 * @param element The element to scroll to.
	 */
	public void scrollIntoView(WebElement element) {
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	}
	
	public void screenShot() throws IOException {
		TakesScreenshot ts= (TakesScreenshot)driver;
File src = ts.getScreenshotAs(OutputType.FILE);
File dest=new File ("screenshot.png");
org.apache.commons.io.FileUtils.copyFile(src, dest);

	}
}
