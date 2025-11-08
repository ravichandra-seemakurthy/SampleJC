package seleniumQ;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Actionsclass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = Functions.InitDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(5000);
		WebElement button = driver.findElement(By.id("twotabsearchtextbox"));
		Actions a = new Actions(driver);
		a.click(button).perform();
		Thread.sleep(5000);
		driver.close();
		

	}

}
