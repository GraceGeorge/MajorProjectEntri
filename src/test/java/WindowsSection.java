import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class WindowsSection extends BaseTest {
	
	@Test
	public void windowsPage ()
	{
		WebElement tabsOption = driver.findElement(By.cssSelector("a[href='/window']"));
		tabsOption.click();
		System.out.println("✅ Clicked on the 'Tabs' option successfully.");
		
		
		WebElement homeButton = driver.findElement(By.id("home"));
		homeButton.click();
		System.out.println("✅ Clicked on the 'Open Home Page' button successfully.");
		
		
		
		String original = driver.getWindowHandle();
		new WebDriverWait(driver, Duration.ofSeconds(10))
		        .until(d -> d != null && d.getWindowHandles().size() > 1);

		for (String h : driver.getWindowHandles()) {
		    if (!h.equals(original)) {
		        driver.switchTo().window(h);
		        break;
		    }
		}

		System.out.println("New tab title: " + driver.getTitle());
		
		
		driver.close();  // close the new tab
		driver.switchTo().window(original);  // switch back to the old window
		System.out.println("✅ Switched back to the original 'Windows' page.");
		
		
		WebElement workspaceTab = driver.findElement(By.linkText("Work-Space"));
		workspaceTab.click();
		System.out.println("✅ Clicked on the 'Work-Space' tab and navigated back successfully.");
				
		
	}

}
