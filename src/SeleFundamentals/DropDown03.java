package SeleFundamentals;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown03 {

	static WebDriver driver;

	// Selecting values without using select class.
	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		String Monthxpath = "//select[@id='month']//option";
		selectDropDownValue(Monthxpath, "Dec");
	}

	public static void selectDropDownValue(String xpathValue, String value) {
		
		List<WebElement> MonthList = driver.findElements(By.xpath("xpathValue"));
		System.out.println(MonthList.size());

		for (int i = 0; i < MonthList.size(); i++) {
			System.out.println(MonthList.get(i).getText());
			if (MonthList.get(i).getText().equals("value")) {
				MonthList.get(i).click();
				break;
			}
		}
	}
}
