package OrangehrmPack02;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PIM extends Login{

		@Test
		public void EmployeeDetail() throws Exception {

			// TO Click PIM menu
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']"))).click();
			
			// TO Verify  the page title
			String actualTitle = driver.getTitle();
			Assert.assertEquals(actualTitle, "OrangeHRM", "PIM page title verification failed");
			
			//TO Click the Add button
			WebElement AddButton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[text()='Add Employee']")));
			AddButton.click();
		}
		}


