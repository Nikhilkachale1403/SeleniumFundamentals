package SeleFundamentals;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown01 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?entry_point=login");

		WebElement Day = driver.findElement(By.id("day"));
		Select sel = new Select(Day);

		sel.selectByContainsVisibleText("14");
		Boolean bool = sel.isMultiple();
		System.out.println(bool);

		List<WebElement> ListDays = sel.getOptions();
		System.out.println(ListDays.size());
		int TotalDays = ListDays.size() - 1;
		System.out.println("Todal count of days are: " + TotalDays);

		for (int i = 0; i < ListDays.size(); i++) {
			String Dayvallu = ListDays.get(i).getText();
			System.out.println(Dayvallu);
			
			if(Dayvallu.equals("15")) {
				ListDays.get(i).click();
				break;
			}
		}
		driver.close();
	}
}
