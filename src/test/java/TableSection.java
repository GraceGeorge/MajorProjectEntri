import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class TableSection extends BaseTest{
	
	@Test
	public void tablePage ()
	{
		WebElement simpleTable = driver.findElement(
	            By.xpath("//a[normalize-space()='Simple table']")
	        );
	        if (simpleTable.isDisplayed() && simpleTable.isEnabled()) {
	            simpleTable.click();
	            System.out.println("Clicked on 'Simple Table' successfully.");
	        } else {
	            System.out.println("'Simple Table' not visible or clickable.");
	        }
	        
	        
	        
	        
	        
	        
	        List<WebElement> headers = driver.findElements(By.cssSelector("table thead th"));
	        int priceIdx = -1;
	        for (int i = 0; i < headers.size(); i++) {
	            String h = headers.get(i).getText().trim();
	            if (h.equalsIgnoreCase("Price")) {
	                priceIdx = i; break;
	            }
	        }
	        if (priceIdx == -1) {
	            throw new RuntimeException("Price column not found.");
	        }

	        // 2) Sum all prices from tbody
	        int sum = 0;
	        List<WebElement> rows = driver.findElements(By.cssSelector("table tbody tr"));
	        for (WebElement row : rows) {
	            List<WebElement> cells = row.findElements(By.cssSelector("td"));
	            if (cells.size() <= priceIdx) continue;
	            String priceText = cells.get(priceIdx).getText().replaceAll("[^0-9]", "");
	            if (!priceText.isEmpty()) sum += Integer.parseInt(priceText);
	        }

	        // 3) Read displayed total (tfoot last cell)
	        WebElement totalCell = driver.findElement(By.xpath("//table//tfoot//td[last()]"));
	        String totalText = totalCell.getText().replaceAll("[^0-9]", "");
	        int displayedTotal = totalText.isEmpty() ? 0 : Integer.parseInt(totalText);

	        // 4) Compare and report
	        if (sum == displayedTotal) {
	            System.out.println("PASS: Sum = " + sum + " matches displayed total " + displayedTotal + ".");
	        } else {
	            System.out.println("FAIL: Sum = " + sum + " but displayed total is " + displayedTotal + ".");
	        }
	        
	        
	        
	        WebElement rajCheckbox = driver.findElement(
	                By.xpath("//td[normalize-space()='Raj']/following-sibling::td//input[@type='checkbox']")
	            );
	            if (rajCheckbox.isDisplayed() && rajCheckbox.isEnabled()) {
	                if (!rajCheckbox.isSelected()) {
	                    rajCheckbox.click();
	                    System.out.println("Marked Raj as present successfully.");
	                } else {
	                    System.out.println("Raj is already marked as present.");
	                }
	            } else {
	                System.out.println("Raj checkbox not visible or not clickable.");
	            }
	            
	            
	            
	            
	            WebElement workspaceTab = driver.findElement(By.linkText("Work-Space"));
	    		workspaceTab.click();
	    		System.out.println("✅ Clicked on the 'Work-Space' tab and navigated back successfully.");
	    				
	          
	        
	}

}
