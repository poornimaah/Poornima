package pratice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Locator1 {

	public static void main(String[] args) throws Throwable
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1");
		driver.manage().window().maximize();
		//id()
//		driver.findElement(By.id("user-name")).sendKeys("standard_user");
//		Thread.sleep(2000);
//		driver.findElement(By.id("password")).sendKeys("secret_sauce");
//		Thread.sleep(2000);
//		driver.findElement(By.id("login-button")).click();
		  
		
		//name()
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		Thread.sleep(2000);
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		Thread.sleep(2000);
		driver.findElement(By.className("btn_action")).click();

	}

}