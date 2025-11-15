
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;



public class POMTest extends BaseTest {

    @Test
    public void clickPageObjectModelButton() throws InterruptedException {
        WebElement pageObjectModel = driver.findElement(By.xpath("//a[normalize-space()='Page Object Model']"));
        pageObjectModel.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        
       
        JavascriptExecutor js = (JavascriptExecutor) driver;
        By priceBtn = By.xpath("//button[contains(@class,'card-footer-item') and contains(.,'109.95')]");
        for (int i = 0; i < 10; i++) {
            if (!driver.findElements(priceBtn).isEmpty()) break;
            js.executeScript("window.scrollBy(0, window.innerHeight);");
            Thread.sleep(400);
        }
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(priceBtn));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
        btn.click();
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js1 = (JavascriptExecutor) driver;
        By addtocartBtn = By.xpath("//button[contains(.,'Add to Cart')]");

        
        WebDriverWait wait2= new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement btn1 = wait.until(ExpectedConditions.visibilityOfElementLocated(addtocartBtn));

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", btn1);
        btn1.click();
        
        WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js2 = (JavascriptExecutor) driver;
        
        List<WebElement> arrows = driver.findElements(By.xpath("//button[contains(@class,'is-pulled-right')]"));
        System.out.println("Right-arrow candidates: " + arrows.size());

        if (!arrows.isEmpty()) {
            WebElement arrow = wait.until(ExpectedConditions.elementToBeClickable(arrows.get(0)));
            js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", arrow);
            js.executeScript("window.scrollBy(0, -120);"); // avoid sticky header overlap
            arrow.click();
            Thread.sleep(200);
        
        WebElement plusButton = driver.findElement(By.xpath("//button[text()='+']"));
        plusButton.click();
        
        WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement checkoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Checkout']")));
        checkoutBtn.click();

        System.out.println("Clicked on Checkout button successfully!");
        
        WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());

        Alert alert = driver.switchTo().alert();
        System.out.println("Alert text: " + alert.getText()); // prints "Checkout Successful!"
        alert.accept(); // clicks OK button

        System.out.println("Alert accepted successfully!");
        
        WebDriverWait wait6 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement continueBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Continue Shopping']"))
        );
        continueBtn.click();

        System.out.println("Clicked the Continue Shopping button successfully!");
        
        WebDriverWait wait7 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement workspaceLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[contains(normalize-space(.),'Work-Space')]")
        		));

     // Scroll into view
     ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", workspaceLink);

     // Wait for element to be visible
     wait.until(ExpectedConditions.visibilityOf(workspaceLink));

     // Wait for element to be clickable
     wait.until(ExpectedConditions.elementToBeClickable(workspaceLink));

     // Finally click
     workspaceLink.click();
        
   
       
        
        }
    }
}




