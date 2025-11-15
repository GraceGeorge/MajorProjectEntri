import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class InputSection extends BaseTest
{
	
	@Test
	public void clickEditUnderInputSection() {
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		 By editLink = By.xpath("//a[contains(text(), 'Edit')]");
		 wait.until(ExpectedConditions.elementToBeClickable(editLink));
		 WebElement editButton = driver.findElement(editLink);
		
	    // Scroll into view if needed
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", editButton);

	    // Click on Edit
	    try {
	    editButton.click();
	    }
	    
	   

	    catch (ElementClickInterceptedException e) {
            System.out.println("⚠️ Click intercepted — using JavaScript click fallback.");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", editButton);
        }

        System.out.println("✅ Clicked on the 'Edit' section successfully!");

        // Step 4: Wait for the full name input field and type the name
        WebElement fullName = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//input[@placeholder='Enter first & last name']")
        ));
        fullName.clear();
        fullName.sendKeys("Grace George");
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));

        System.out.println("✅ Entered full name successfully!");
        
        /*WebElement appendInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[normalize-space()='Append a text and press keyboard tab']")));
        appendInput.click();
        appendInput.sendKeys(" dear");
        appendInput.sendKeys(Keys.TAB);
        
        String updatedValue = appendInput.getAttribute("value");
        System.out.println("✅ Upated value in field");*/
        By appendLocator = By.xpath("//label[normalize-space()='Append a text and press keyboard tab']/following::input[1]");
        WebElement appendInput = new WebDriverWait(driver, Duration.ofSeconds(12))
                .until(ExpectedConditions.elementToBeClickable(appendLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", appendInput);
        appendInput.click();
        appendInput.sendKeys(" dear", Keys.TAB);
        System.out.println("✓ Appended text and pressed TAB.");
        WebDriverWait wait11 = new WebDriverWait(driver, Duration.ofSeconds(20));
        
        
        By whatInside = By.xpath("//label[normalize-space()='What is inside the text box']/following::input[1]");
        WebElement box = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(whatInside));
        String inside = box.getAttribute("value");
        System.out.println("Text inside the box: " + inside);
        
        WebElement clearBox = driver.findElement(By.id("clearMe"));
        clearBox.clear();
        System.out.println("✅ Clear the text field successfully");
        
        WebElement disabledField = driver.findElement(By.id("noEdit"));
        String disabledAttr = disabledField.getAttribute("disabled");
        
        if(disabledAttr != null) {
        	System.out.println(" field is disabled");
        	
        }
        
        else {
        	System.out.println("field is enabled");
        }
        
        WebElement readonlyField = driver.findElement(By.id("dontwrite"));
        String readonlyAttr = readonlyField.getAttribute("readonly");
        if (readonlyAttr != null) {
        	System.out.println("text field is read only");
        }
        else {
        	System.out.println(" text field is not read only");
        }
        
        
        WebDriverWait wait111 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement workspaceTab = wait111.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Work-Space']")));
        workspaceTab.click();
        
    }
}