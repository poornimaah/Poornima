package pratice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practical {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		driver.findElement(By.xpath("//input[contains(@placeholder,'S')]")).sendKeys("shoes for men");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		



	}
	

}
