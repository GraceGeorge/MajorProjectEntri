import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ElementsSection extends BaseTest{
	
	
	@Test
	public void openDropDownPage()
	{
		WebElement findElementsBtn = driver.findElement(By.linkText("Find Elements"));
		if (findElementsBtn.isDisplayed()) {
		    findElementsBtn.click();
		    System.out.println("Clicked on the 'Find Elements' option successfully.");
		    
		
		    WebElement searchBar = driver.findElement(By.name("username"));
		    searchBar.sendKeys("ortonikc");
		    WebElement searchButton = driver.findElement(By.id("search"));
		    searchButton.click();
		    System.out.println("Entered 'ortonikc' and clicked on the Search button successfully.");
		    
		    
		 // Wait until the user's profile image (avatar) becomes visible on the page
		    WebElement avatar = new WebDriverWait(driver, Duration.ofSeconds(10))
		        .until(ExpectedConditions.visibilityOfElementLocated(
		            By.cssSelector("img[src*='avatars.githubusercontent.com']")));

		    // Use JavaScript to confirm the image has fully loaded and is not broken
		    boolean isImageLoaded = (Boolean) ((JavascriptExecutor) driver)
		        .executeScript("return arguments[0].complete && arguments[0].naturalWidth > 0;", avatar);

		    // Assert (verify) that the image is displayed and properly loaded
		    Assert.assertTrue(avatar.isDisplayed() && isImageLoaded,
		        "❌ User avatar image is missing or not loaded.");

		    // Print success message in console if image is present and valid
		    System.out.println("✅ User avatar image is displayed and loaded successfully.");
		    
		    
		    WebElement workspaceTab = driver.findElement(By.linkText("Work-Space"));
			workspaceTab.click();
			System.out.println("✅ Clicked on the 'Work-Space' tab and navigated back successfully.");
		    
		    
		   
		}
	}

}
