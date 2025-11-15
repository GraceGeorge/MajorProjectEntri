import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class FramesSection extends BaseTest {

    @Test
    public void firstName_thenBackToWorkspace() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Open the Frames page (Inner HTML card)
        WebElement innerHtml = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@href='/frame' and normalize-space()='Inner HTML']")));
        innerHtml.click();
        wait.until(ExpectedConditions.urlContains("/frame"));

        // Switch to OUTER frame (try by id, else by index 0)
        try {
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("firstFr"));
        } catch (Exception ignore) {
            wait.until(d -> d.findElements(By.tagName("iframe")).size() > 0);
            driver.switchTo().frame(0);
        }

        // Enter FIRST NAME only
        WebElement firstName = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.name("fname")));
        firstName.clear();
        firstName.sendKeys("Grace");

        // Back to main page
        driver.switchTo().defaultContent();

        // Go back to Work-Space (/test)
        WebElement workSpace = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/test']")));
        workSpace.click();
        wait.until(ExpectedConditions.urlContains("/test"));

        System.out.println("✅ Entered First Name and returned to Work-Space.");
    }
}
