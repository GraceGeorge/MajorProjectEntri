import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class DropDownSection extends BaseTest
{
	@Test
	public void openDropDownPage()
	{
		
		By dropdownLink = By.xpath("//a[@class='card-footer-item' and @href='/dropdowns']");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement link = wait.until(ExpectedConditions.elementToBeClickable(dropdownLink));
		
		By selectFruit = By.id("fruits");
		WebElement dropdownElement = wait.until(ExpectedConditions.visibilityOfElementLocated(selectFruit));
		
		Select fruitDropdown = new Select(dropdownElement);
		fruitDropdown.selectByVisibleText("Apple");
		
		System.out.println("Successfully selected apple");
		
		 WebElement heroDropdown = driver.findElement(By.id("superheros"));
		 Select selectHero = new Select(heroDropdown);
		 selectHero.selectByVisibleText("Ant-Man");
		 
		 WebElement selected = selectHero.getFirstSelectedOption();
	     System.out.println("Selected hero: " + selected.getText());

	   
	     
	     WebElement langDropdown = driver.findElement(By.id("lang"));
	     Select selectLang = new Select(langDropdown);
	     List<WebElement> allOptions = selectLang.getOptions();
	  
	     int lastIndex = allOptions.size() - 1;
	        selectLang.selectByIndex(lastIndex);


	        WebElement selectedOption = selectLang.getFirstSelectedOption();
	        System.out.println("\nSelected last programming language: " + selectedOption.getText());
	        
	        WebElement countryDropdown = driver.findElement(By.id("country"));
	        Select selectCountry = new Select(countryDropdown);
	        selectCountry.selectByValue("India");
	        WebElement selectedOption1 = selectCountry.getFirstSelectedOption();
	        System.out.println("Selected country: " + selectedOption1.getText());

	        
	        
	        
	        WebElement workspaceLink = wait.until(ExpectedConditions.presenceOfElementLocated(
	                By.xpath("//a[contains(normalize-space(.),'Work-Space')]")
	        		));
	     ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", workspaceLink);

	     wait.until(ExpectedConditions.visibilityOf(workspaceLink));
	     wait.until(ExpectedConditions.elementToBeClickable(workspaceLink));
	     workspaceLink.click();
		
		

}
}
