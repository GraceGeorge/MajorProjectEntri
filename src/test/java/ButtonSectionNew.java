import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ButtonSectionNew extends BaseTest {

    @Test
    public void clickGotoHomeAndReturn() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1) Open the Button page from Work-Space
        WebElement clickLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/button']")));
        clickLink.click();
        wait.until(ExpectedConditions.urlContains("/button"));

        // Ensure document is ready
        wait.until(d -> "complete".equals(
            ((JavascriptExecutor) d).executeScript("return document.readyState")));

       
        WebElement goHome = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("home")));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", goHome);

        // Try normal click; if it doesn't navigate, fall back to JS click
        try {
            wait.until(ExpectedConditions.elementToBeClickable(goHome)).click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", goHome);
        }

        // 3) Verify we reached the Home page
        wait.until(ExpectedConditions.or(
            ExpectedConditions.urlToBe("https://letcode.in/"),
            ExpectedConditions.urlToBe("https://letcode.in")));

        // 4) Use driver navigation command to come back to Button page
        driver.navigate().back();
        wait.until(ExpectedConditions.urlContains("/button"));

        System.out.println("✅ Clicked 'Goto Home' and returned to Button page.");
    }
}
