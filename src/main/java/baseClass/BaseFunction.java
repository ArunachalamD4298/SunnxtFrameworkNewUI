package baseClass;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class BaseFunction {
    protected WebDriver driver;

    public void setBrowser(String browser){
        if(browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();

            //Below code is for blocking notifications
            ChromeOptions options= new ChromeOptions();
            Map<String,Object> prefs= new HashMap<>();
            prefs.put("profile.default_content_setting_values.notifications",2);
            options.setExperimentalOption("prefs",prefs);
            //options.addArguments("--disable-notifications");

            driver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();

            //Below code is for blocking notifications
            FirefoxOptions options=new FirefoxOptions();
            //options.addPreference("dom.webnotifications.enabled",false);
            options.addPreference("dom.push.enabled",false);
            options.addPreference("permissions.default.desktop-notification",2);

            driver =new FirefoxDriver(options);
        }else {
            throw new IllegalArgumentException("Unsupported browser" +browser);
        }
        driver.manage().window().maximize();
        driver.get("https://preprodpwa.sunnxt.in/");
    }

    public void closeBrowser(){
        driver.close();
    }
    public void quitBrowser(){
        driver.quit();
    }

public String randomEmailGenerator(){
    Random random =new Random();
    String rand ="nptuae"+Integer.toString(random.nextInt(10000))+"@hotmail.com";
    System.out.println(rand);
    return rand;
}

public void implicitWait(int seconds){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
}



}
