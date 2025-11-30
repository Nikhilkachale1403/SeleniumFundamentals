package SeleFundamentals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?entry_point=login");

		WebElement Day = driver.findElement(By.id("day"));
		WebElement Month = driver.findElement(By.id("month"));
		WebElement Year = driver.findElement(By.id("year"));

		Select sel = new Select(Day);
		Select sel1 = new Select(Month);
		Select sel2 = new Select(Year);

		/*
		 * sel.selectByVisibleText("14"); sel1.selectByVisibleText("Mar");
		 * sel2.selectByVisibleText("1996"); System.out.println(sel.isMultiple());
		 */

		/*
		 * sel.selectByIndex(10); sel1.selectByIndex(7); sel2.selectByIndex(6);
		 */

		/*
		 * sel.selectByValue("10"); sel1.selectByValue("4"); sel2.selectByValue("2005");
		 */

		//For Multiple drop down.
		selectdropdown(Day, "14");
		selectdropdown(Month, "Mar");
		selectdropdown(Year, "1996");
	}

	public static void selectdropdown(WebElement element, String value) {

		Select sel = new Select(element);
		sel.selectByVisibleText(value);
	}
}
