import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class FormSectionNew extends BaseTest {

    @Test
    public void fillForms() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // --- Open the All in One form ---
        WebElement allInOne = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("All in One")));
        allInOne.click();

        // --- Basic details ---
        WebElement firstName = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("firstname")));
        firstName.clear();
        firstName.sendKeys("Grace");

        WebElement lastName = driver.findElement(By.id("lasttname"));
        lastName.clear();
        lastName.sendKeys("George");

        WebElement email = driver.findElement(By.id("email"));
        email.clear();
        email.sendKeys("gracegeorge@gmail.com");

        // --- Country Code dropdown ---
        WebElement ccSelect = driver.findElement(
            By.xpath("//label[normalize-space()='Country code']/following-sibling::div//select"));
        new Select(ccSelect).selectByVisibleText("India (+91)");

        // --- Address details ---
        driver.findElement(By.id("Phno")).sendKeys("9876543210");
        driver.findElement(By.id("Addl1")).sendKeys("Hira Info City");
        driver.findElement(By.id("Addl2")).sendKeys("Near Zam Zam");
        driver.findElement(By.id("state")).sendKeys("Kerala");
        driver.findElement(By.id("postalcode")).sendKeys("678683");

        // --- Country dropdown ---
        WebElement countrySelect = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//label[@id='country']/following-sibling::div//select")));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", countrySelect);
        new Select(countrySelect).selectByVisibleText("India");

        // --- Date of Birth (dd-MM-yyyy) ---
        WebElement dob = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("Date")));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", dob);
        dob.clear();
        dob.sendKeys("14-05-1996");

        // --- Gender: Female ---
        WebElement female = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//label[normalize-space()='Gender']/following-sibling::div//label[normalize-space()='Female']")));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", female);
        female.click();

        // --- I agree checkbox (forcefully tick and verify) ---
        WebElement agreeLabel = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//label[contains(@class,'checkbox')][.//input[@type='checkbox' and @required]]")));
        WebElement agreeInput = agreeLabel.findElement(By.xpath(".//input[@type='checkbox']"));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", agreeLabel);
        try {
            agreeLabel.click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", agreeLabel);
        }

        boolean ticked = (Boolean) js.executeScript("return arguments[0].checked;", agreeInput);
        if (!ticked) {
            js.executeScript(
                "arguments[0].checked=true; arguments[0].dispatchEvent(new Event('change',{bubbles:true}));",
                agreeInput
            );
        }
        System.out.println("✅ 'I agree' checkbox selected: " + js.executeScript("return arguments[0].checked;", agreeInput));

        // --- Submit the form ---
        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[normalize-space()='Submit'] | //input[@type='submit' and @value='Submit']")));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", submit);
        submit.click();

        // --- Return to Work-Space (/test) ---
        driver.navigate().to("https://letcode.in/test");
        wait.until(ExpectedConditions.urlContains("/test"));
        System.out.println("✅ Form filled successfully and returned to Work-Space.");
    }
}
