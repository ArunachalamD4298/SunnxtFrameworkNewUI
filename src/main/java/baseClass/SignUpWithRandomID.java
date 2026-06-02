package baseClass;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;
 
import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
import io.github.bonigarcia.wdm.WebDriverManager;
 
public class SignUpWithRandomID {
	 
    public static void redirectionToSignup() throws InterruptedException {
        System.out.println("How many accounts need to be created?");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
 
        for (int i = 1; i <= n; i++) {
            System.out.println("\n========== Creating Account " + i + " of " + n + " ==========");
 
            ChromeOptions options = new ChromeOptions();
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("profile.default_content_setting_values.notifications", 2);
            options.setExperimentalOption("prefs", prefs);
            options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
 
            WebDriverManager.chromedriver().setup();
            WebDriver driver = new ChromeDriver(options);
            driver.manage().window().maximize();
 
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
 
            try {
                // =========================================================
                // STEP 1: SIGNUP & DEMOGRAPHICS
                // =========================================================
                System.out.println("Step 1: Navigating to site...");
                driver.get("https://preprodpwa.sunnxt.in/");
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[text()='Tamil']"))).click();
                System.out.println("  -> Selected Tamil language.");
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[text()='Done']"))).click();
                System.out.println("  -> Clicked Done.");
 
                // Wait for page to settle after Done click
                Thread.sleep(2000);
 
                // Retry hover on profile icon to handle stale element after page re-render
                Actions act = new Actions(driver);
                int retries = 3;
                while (retries > 0) {
                    try {
                        WebElement profileIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[@class='relative group inline-block pointer-events-auto']")));
                        act.moveToElement(profileIcon).perform();
                        System.out.println("  -> Hovered on profile icon.");
                        break;
                    } catch (StaleElementReferenceException e) {
                        System.out.println("  -> Stale element on profile icon, retrying... (" + retries + " left)");
                        retries--;
                        Thread.sleep(1000);
                    }
                }
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[text()='Log In']"))).click();
                System.out.println("  -> Clicked Log In.");
 
                String rand = "sms" + ((new Random().nextInt(9999)) + 1) + "@hotmail.com";
                System.out.println("  -> Using email: " + rand);
 
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.name("email"))).sendKeys(rand);
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[text()='Continue']"))).click();
 
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.name("newPassword"))).sendKeys("A1234567");
                driver.findElement(By.name("confirmPassword")).sendKeys("A1234567");
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[text()='Create Account']"))).click();
                System.out.println("  -> Account creation submitted.");
 
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h3[text()='Almost done!']")));
                System.out.println("  -> Demographics page loaded.");
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//div[contains(@class,'newsignin_dropdown_input')])[1]"))).click();
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[text()='Male']"))).click();
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//div[contains(@class,'newsignin_dropdown_input')])[2]"))).click();
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[text()='18 - 24 Years']"))).click();
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[text()='Save']"))).click();
                System.out.println("  -> Demographics saved.");
 
                // =========================================================
                // STEP 2: NAVIGATE TO SUBSCRIPTION PAGE
                // =========================================================
                System.out.println("\nStep 2: Navigating to subscription...");
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@class='relative group inline-block']"))).click();
                Thread.sleep(3000);
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//div[@class='flex flex-col items-center justify-end'])[2]"))).click();
                System.out.println("  -> Selected subscription plan.");
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[text()='Proceed']"))).click();
                System.out.println("  -> Clicked Proceed.");
 
                // =========================================================
                // STEP 3: FILL PAYMENT DETAILS
                // =========================================================
                System.out.println("\nStep 3: Filling payment details...");
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//div[text()='Credit / Debit / ATM Card'])[1]"))).click();
                System.out.println("  -> Selected Credit/Debit Card.");
 
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("(//input[@placeholder='Enter 16 digit Card Number'])[1]")))
                    .sendKeys("5555555555554444");
 
                driver.findElement(
                    By.xpath("(//input[@placeholder='MM / YY'])[1]")).sendKeys("0526");
 
                driver.findElement(
                    By.xpath("(//input[@placeholder='CVV'])[1]")).sendKeys("056");
 
                driver.findElement(
                    By.xpath("(//input[@placeholder='Name on Card'])[1]")).sendKeys("Test User");
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//span[text()='Choose State'])[1]"))).click();
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//div[text()='Andaman and Nicobar Islands'])[1]"))).click();
                System.out.println("  -> Card details filled.");
 
                // =========================================================
                // STEP 4: HANDLE PAYMENT POPUP WINDOW
                // =========================================================
                System.out.println("\nStep 4: Submitting payment and waiting for popup...");
 
                String parentWindow = driver.getWindowHandle();
                System.out.println("  -> Parent window handle: " + parentWindow);
 
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//button[text()='Continue'])[1]"))).click();
                System.out.println("  -> Clicked Continue. Waiting for popup window...");
 
                wait.until(ExpectedConditions.numberOfWindowsToBe(2));
                System.out.println("  -> Popup window detected!");
 
                Set<String> allWindows = driver.getWindowHandles();
                System.out.println("  -> Total windows open: " + allWindows.size());
 
                String popupWindow = null;
                for (String win : allWindows) {
                    if (!win.equals(parentWindow)) {
                        popupWindow = win;
                        break;
                    }
                }
 
                driver.switchTo().window(popupWindow);
                System.out.println("  -> Switched to popup. Title: " + driver.getTitle());
                System.out.println("  -> Popup URL: " + driver.getCurrentUrl());
 
                // Button 1: Secure & Continue
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("submit-action"))).click();
                System.out.println("  -> Clicked Button 1 (Secure & Continue) directly.");
 
                Thread.sleep(3000);
 
                // Button 2: Success
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@data-val='S' and @class='success']"))).click();
                System.out.println("  -> Clicked Button 2 (Success) directly.");
 
                Thread.sleep(3000);
 
                driver.switchTo().window(parentWindow);
                System.out.println("  -> Switched back to parent window.");
 
                System.out.println("\n========== Account " + i + " complete ==========");
 
            } catch (Exception e) {
                System.out.println("ERROR on account " + i + ": " + e.getMessage());
                e.printStackTrace();
            } finally {
                driver.quit();
                System.out.println("Browser closed for account " + i + ".");
            }
        }
 
        System.out.println("\nAll accounts processed successfully.");
    }
 
    public static void main(String[] args) throws InterruptedException {
        redirectionToSignup();
    }
}