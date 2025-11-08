package seleniumQ;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SelectDDClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = Functions.InitDriver();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		WebElement SelectDD = driver.findElement(By.id("course"));
		Select select = new Select(SelectDD);
		select.selectByVisibleText("Java");
		
		Functions f= new Functions();
		f.Wrapup(driver);
		
		
		
		
	}

}
