import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class AlertSection extends BaseTest {
	
	@Test
	public void testAlert() throws InterruptedException
	{
	WebElement dialogLink = driver.findElement(
		    By.xpath("//a[@href='/alert' and normalize-space()='Dialog']"));
	dialogLink.click();
	
	
	try {
        Thread.sleep(2000);
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement simpleAlertButton = driver.findElement(By.id("accept"));
    simpleAlertButton.click();
    Alert alert = wait.until(ExpectedConditions.alertIsPresent());
    alert.accept();
    
    
    WebElement confirmButton = driver.findElement(By.xpath("//button[@id='confirm']"));
    confirmButton.click();
    Alert alert1 = driver.switchTo().alert();
    String alertText = alert1.getText();
    System.out.println("Alert says: " + alertText);
    alert1.dismiss();
    
    
    WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
    WebElement promptButton = wait1.until(ExpectedConditions.elementToBeClickable(By.id("prompt")));
    promptButton.click();
    Alert alert11 = wait1.until(ExpectedConditions.alertIsPresent());
    System.out.println("Alert text: " + alert11.getText());
    alert.dismiss();
    
    
 // Modern (Sweet) Alert
    WebElement modernAlertButton = wait.until(
        ExpectedConditions.elementToBeClickable(By.id("modern")));
    modernAlertButton.click();

    // Wait until the modern alert content is visible
    By modalCard = By.xpath("//div[contains(@class,'modal-content')]");
    wait.until(ExpectedConditions.visibilityOfElementLocated(modalCard));

    // Locate and click the Close icon button (uses aria-label='close')
    By closeButtonLocator = By.xpath("//button[@aria-label='close']");
    WebElement closeButton = wait.until(
        ExpectedConditions.elementToBeClickable(closeButtonLocator));
    closeButton.click();

    // Wait until the modern alert disappears completely before proceeding
    wait.until(ExpectedConditions.invisibilityOfElementLocated(modalCard));

    
    
    
    WebElement workspaceLink = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//a[contains(normalize-space(.),'Work-Space')]")
    		));
 ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", workspaceLink);

 wait.until(ExpectedConditions.visibilityOf(workspaceLink));
 wait.until(ExpectedConditions.elementToBeClickable(workspaceLink));
 workspaceLink.click();
    

    
    
	}

}
