import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class RadioSectionNew extends BaseTest {

    @Test
    public void testRadioPage() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Open the Radio card and confirm navigation
        WebElement radioCard = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("a[href='/radio']")));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", radioCard);
        try { wait.until(ExpectedConditions.elementToBeClickable(radioCard)).click(); }
        catch (Exception e) { js.executeScript("arguments[0].click();", radioCard); }
        wait.until(ExpectedConditions.urlContains("/radio"));

        // --- Section 1: first group (ids one/two) ---
        WebElement one = wait.until(ExpectedConditions.elementToBeClickable(By.id("one")));
        WebElement two = wait.until(ExpectedConditions.elementToBeClickable(By.id("two")));
        one.click();
        two.click();
        boolean oneSel = one.isSelected();
        boolean twoSel = two.isSelected();
        System.out.println("First radio selected: " + oneSel);
        System.out.println("Second radio selected: " + twoSel);
        System.out.println((!oneSel && twoSel)
                ? "✅ Only one radio button can be selected (correct)."
                : "❌ Unexpected selection behavior.");

        // --- Section 2: Find the bug? (ids nobug/bug) ---
        WebElement noBug = wait.until(ExpectedConditions.elementToBeClickable(By.id("nobug")));
        WebElement bug = wait.until(ExpectedConditions.elementToBeClickable(By.id("bug")));
        noBug.click();
        Thread.sleep(300);
        bug.click();
        boolean noBugSel = noBug.isSelected();
        boolean bugSel = bug.isSelected();
        System.out.println("Yes radio selected: " + noBugSel);
        System.out.println("No radio selected: " + bugSel);
        System.out.println((noBugSel && bugSel)
                ? "BUG FOUND: Both 'Yes' and 'No' radios are selected at once!"
                : "Behavior is correct (only one is selected).");

        // --- Section 3: Which one is selected (reuse one/two) ---
        one.click();
        Thread.sleep(300);
        two.click();
        boolean oneSel2 = one.isSelected();
        boolean twoSel2 = two.isSelected();
        if (oneSel2 && twoSel2) {
            System.out.println("BUG FOUND: Both Yes and No are selected!");
        } else if (oneSel2) {
            System.out.println("Only Yes is selected.");
        } else if (twoSel2) {
            System.out.println("Only No is selected.");
        } else {
            System.out.println("None are selected.");
        }

        // --- Return to Work-Space ---
        WebElement workSpace = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("a[href='/test']")));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", workSpace);
        try { wait.until(ExpectedConditions.elementToBeClickable(workSpace)).click(); }
        catch (Exception e) { js.executeScript("arguments[0].click();", workSpace); }
        wait.until(ExpectedConditions.urlContains("/test"));
        System.out.println("✅ Returned to Work-Space page.");
    }
}
