package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class classEx2 {
	public static void main(String[] args) throws Throwable {
		

		ChromeDriver driver=new ChromeDriver();
//		driver.get("https://www.saucedemo.com/v1");
//		driver.manage().window().maximize();
//		
//		WebElement UserName = driver.findElement(By.name("user-name"));
//		UserName.sendKeys("Nandana");
//		Thread.sleep(2000);
//		UserName.clear();
//		UserName.sendKeys("standard_user");
//		
//		WebElement PassWord = driver.findElement(By.id("password"));
//		PassWord.sendKeys("secret_sauce");
//		PassWord.submit();
		//driver.findElement(By.cssSelector("[type='submit']")).click();
		
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		WebElement searchBar = driver.findElement(By.cssSelector("[type='text']"));
		searchBar.sendKeys("puma");
		//searchBar.submit();
		driver.findElement(By.xpath("//button[@type='submit']")).click();

	}



}
