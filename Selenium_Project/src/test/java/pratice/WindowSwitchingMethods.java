package pratice;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowSwitchingMethods {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("iphone");
		driver.findElement(By.cssSelector("[type=submit]")).click();
		
		String pid = driver.getWindowHandle();
		System.out.println(pid);
		
		driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (White, 128 GB)']")).click();
		
		Set<String> allWin = driver.getWindowHandles();
		System.out.println(allWin);
		//close the window that the driver currently focused
		//driver.close();
		//close all the windows including browser
		driver.quit();
	}
	

}
