import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class MultiSelectSection extends BaseTest{
	@Test
	 public void exploreMultiSelect()
	 {
		 WebElement aui4Link = driver.findElement(By.xpath("//a[normalize-space()='AUI - 4']"));
		 if (aui4Link.isDisplayed() && aui4Link.isEnabled()) {
	            aui4Link.click();
	            System.out.println("Clicked on 'AUI-4' option successfully.");
	        } else {
	            System.out.println("'AUI-4' option not visible or clickable.");
	        }
		 
		 
		 WebElement playwright = driver.findElement(
			        By.xpath("//*[normalize-space()='Playwright']")
			    );
			    if (playwright.isDisplayed() && playwright.isEnabled()) {
			        playwright.click();
			        System.out.println("Selected 'Playwright' successfully.");
			    } else {
			        System.out.println("'Playwright' not visible or clickable.");
			    }
			    
			    
		
		WebElement kurimurai = driver.findElement(By.xpath("//*[normalize-space()='Kurimurai']"));
			        if (kurimurai.isDisplayed() && kurimurai.isEnabled()) {
			            kurimurai.click();
			            System.out.println("Selected 'Kurimurai' successfully.");
			        } else {
			            System.out.println("'Kurimurai' not visible or clickable.");
			        }
			        
			        
			        
	    WebElement selenium = driver.findElement(By.xpath("//*[normalize-space()='Selenium']"));
			            if (selenium.isDisplayed() && selenium.isEnabled()) {
			                selenium.click();
			                System.out.println("Selected 'Selenium' successfully.");
			            } else {
			                System.out.println("'Selenium' not visible or clickable.");
			            }
			        
			            
			            
	    WebElement protractor = driver.findElement(
			                    By.xpath("//*[normalize-space()='Protractor']"));
			                if (protractor.isDisplayed() && protractor.isEnabled()) {
			                    protractor.click();
			                    System.out.println("Selected 'Protractor' successfully.");
			                } else {
			                    System.out.println("'Protractor' not visible or clickable.");
			                }
			                
			                
			                
	   WebElement appium = driver.findElement(
			                        By.xpath("//*[normalize-space()='Appium']")
			                    );
			                    if (appium.isDisplayed() && appium.isEnabled()) {
			                        appium.click();
			                        System.out.println("Selected 'Appium' successfully.");
			                    } else {
			                        System.out.println("'Appium' not visible or clickable.");
			                    }
			                    
			                    
			                    
			                    
	   WebElement testNg = driver.findElement(
			                            By.xpath("//*[normalize-space()='TestNg']")
			                        );
			                        if (testNg.isDisplayed() && testNg.isEnabled()) {
			                            testNg.click();
			                            System.out.println("Selected 'TestNg' successfully.");
			                        } else {
			                            System.out.println("'TestNg' not visible or clickable.");
			                        }
			        
			                     
			                        
			                        
			                        
	   WebElement postman = driver.findElement(
			                                By.xpath("//*[normalize-space()='Postman']")
			                            );
			                            if (postman.isDisplayed() && postman.isEnabled()) {
			                                postman.click();
			                                System.out.println("Selected 'Postman' successfully.");
			                            } else {
			                                System.out.println("'Postman' not visible or clickable.");
			                            }
	    
			                            
			                            
			                            
			                            
	   WebElement cypress = driver.findElement(By.xpath("//*[normalize-space()='Cypress']"));
			                                if (cypress.isDisplayed() && cypress.isEnabled()) {
			                                    cypress.click();
			                                    System.out.println("Selected 'Cypress' successfully.");
			                                } else {
			                                    System.out.println("'Cypress' not visible or clickable.");
			                                }
			                                
			                                
	  WebElement webdriverIo = driver.findElement(By.xpath("//*[normalize-space()='Webdriver.io']"));
			                                    if (webdriverIo.isDisplayed() && webdriverIo.isEnabled()) {
			                                        webdriverIo.click();
			                                        System.out.println("Selected 'Webdriver.io' successfully.");
			                                    } else {
			                                        System.out.println("'Webdriver.io' not visible or clickable.");
			                                    }
			                                    
			                                    
			                                    
			  WebElement letCode = driver.findElement(By.xpath("//*[normalize-space()='LetCode']"));
			                                        if (letCode.isDisplayed() && letCode.isEnabled()) {
			                                            letCode.click();
			                                            System.out.println("Selected 'LetCode' successfully.");
			                                        } else {
			                                            System.out.println("'LetCode' not visible or clickable.");
			                                        }
			                                        
			                                        
			                                        
			   WebElement workSpaceTab = driver.findElement(By.xpath("//a[@routerlink='/test' and contains(.,'Work-Space')]"));
			                                            if (workSpaceTab.isDisplayed() && workSpaceTab.isEnabled()) {
			                                                workSpaceTab.click();
			                                                System.out.println("Returned to 'Work-Space' page successfully.");
			                                            } else {
			                                                System.out.println("'Work-Space' tab not visible or clickable.");
			                                            }
			                               
		 
		 
	 }

}
