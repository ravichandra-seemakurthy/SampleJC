package seleniumQ;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Functions {
	
	public static WebDriver InitDriver() {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		return driver;
		
	}
	
	public void Wrapup(WebDriver Driver) {
		Driver.close();
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

	}

}
