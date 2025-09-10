package PopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocatorEx {
	public static void main(String[] args) throws Throwable {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[text()='Log in']")).click();
//		driver.findElement(By.xpath("//input[@value='Log in']")).click();
//		String msg = driver.findElement(By.xpath("//span[starts-with(text(),'Login was')]")).getText();
//		System.out.println(msg);
//		WebElement searchBox=driver.findElement(By.xpath("//input[@value='Search store']"));
//		driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(searchBox)).click();
//		
//		WebElement searchBoxs=driver.findElement(By.cssSelector("[type='submit']"));
//		driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(searchBox)).click();
		
		
		//above
//		driver.findElement(By.xpath("//a[text()='Log in']")).click();
//		WebElement passwordTxt=driver.findElement(By.id("Password"));
//		driver.findElement(RelativeLocator.with(By.tagName("input")).above(passwordTxt)).sendKeys("abc@gmail.com");
		
		//below
//		driver.findElement(By.xpath("//a[text()='Log in']")).click();
//		WebElement emailTxt=driver.findElement(By.id("Email"));
//		driver.findElement(RelativeLocator.with(By.tagName("input")).below(emailTxt)).sendKeys("password");
		
		
		
		//near
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		WebElement ele=driver.findElement(By.xpath("//a[text()='Log in']"));
		driver.findElement(RelativeLocator.with(By.tagName("input")).near(ele)).sendKeys("Tables");
		
		
		
		
		

}
}