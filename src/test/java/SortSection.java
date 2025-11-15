import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class SortSection extends BaseTest{
	
	
	@Test
	public void sortOption() {
	    WebElement aui3Link = driver.findElement(By.xpath("//a[normalize-space()='AUI - 3']"));
	    if (aui3Link.isDisplayed() && aui3Link.isEnabled()) {
	        aui3Link.click();
	        System.out.println("AUI-3 option clicked successfully.");
	    } else {
	        System.out.println("AUI-3 option not visible or not clickable.");
	    }
	    
	    
	    
	    WebElement source = driver.findElement(
	            By.xpath("(//div[contains(@class,'cdk-drop-list')])[1]//*[normalize-space()='Get to work']"));
	    WebElement target = driver.findElement(
	            By.xpath("(//div[contains(@class,'cdk-drop-list')])[2]"));
	    Actions act = new Actions(driver);
	        act.dragAndDrop(source, target).perform();
	    System.out.println("Moved 'Get to work' to Done section.");
	    
	    
	    
	    WebElement source1 = driver.findElement(
	            By.xpath("(//div[contains(@class,'cdk-drop-list')])[1]//*[normalize-space()='Pick up groceries']")
	        );
	        WebElement target1 = driver.findElement(
	            By.xpath("(//div[contains(@class,'cdk-drop-list')])[2]")
	        );
	        Actions act1 = new Actions(driver);
	        act1.dragAndDrop(source1, target1).perform();
	        System.out.println("Moved 'Pick up groceries' to Done section.");
	        
	        
	        
	        WebElement source11 = driver.findElement(
	                By.xpath("(//div[contains(@class,'cdk-drop-list')])[1]//*[normalize-space()='Go home']"));
	            WebElement target11 = driver.findElement(
	                By.xpath("(//div[contains(@class,'cdk-drop-list')])[2]"));
	            Actions act11 = new Actions(driver);
	            act11.dragAndDrop(source11, target11).perform();
	            System.out.println("Moved 'Go home' to Done section.");
	            
	            
	            WebElement source111 = driver.findElement(
	                    By.xpath("(//div[contains(@class,'cdk-drop-list')])[1]//*[normalize-space()='Fall asleep']")
	                );
	                WebElement target111 = driver.findElement(
	                    By.xpath("(//div[contains(@class,'cdk-drop-list')])[2]")
	                );
	                Actions act111 = new Actions(driver);
	                act111.dragAndDrop(source111, target111).perform();
	                System.out.println("Moved 'Fall asleep' to Done section.");
	                
	                
	                
	                WebElement workSpaceTab = driver.findElement(
	                        By.xpath("//a[@routerlink='/test' and contains(.,'Work-Space')]")
	                    );
	                    if (workSpaceTab.isDisplayed() && workSpaceTab.isEnabled()) {
	                        workSpaceTab.click();
	                        System.out.println("Clicked on the 'Work-Space' tab successfully.");
	                    } else {
	                        System.out.println("'Work-Space' tab is not visible or not clickable.");
	                    }
	    
	            
	            
	        
	        
	        
	   
	    
	    
	    
	    
	}

}
