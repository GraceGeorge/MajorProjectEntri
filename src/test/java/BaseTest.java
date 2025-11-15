
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    protected WebDriver driver;
    //protected WebDriverWait wait;

    @BeforeClass
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://letcode.in/test");
        Thread.sleep(15000);
    }

    /*@AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }*/
}