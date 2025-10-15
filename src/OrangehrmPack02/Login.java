package OrangehrmPack02;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Login extends BaseCode{
	    public static WebDriverWait wait;
	    
	    @Test
	    public void login() {
	        wait = new WebDriverWait(driver, 10);
	        
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("Admin");
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys("admin123");
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"))).click(); 
	     //   wait.until(ExpectedConditions.urlContains("//button[text()=' Login ']"))).click();
	        
	        //  TO Verify login was successful
	        wait.until(ExpectedConditions.urlContains("dashboard"));
	        
	                            
	        String actualTitle1= driver.getTitle();
	        Assert.assertEquals(actualTitle1, "//Title verification pass");
	        String actualTitle = driver.getTitle();
	        Assert.assertEquals(actualTitle, "OrangeHRM", "Title verification failed");
	    }
	}


