package OrangehrmPack02;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseCode {
	 public static WebDriver driver;

	    @BeforeTest
	    public void Setup() {
	        //System.setProperty("webdriver.gecko.driver","D:\\\\selenium\\\\geckodriver.exe");
	        System.setProperty("webdriver.gecko.driver","D:\\selenium\\geckodriver.exe");
	        driver = new FirefoxDriver();
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	        driver.manage().window().maximize();
	    }

	    @AfterTest
	    public void closeBrowser() {
	    //    driver.close();
	    }
	

}
