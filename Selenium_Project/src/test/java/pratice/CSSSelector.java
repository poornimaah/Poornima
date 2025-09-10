package pratice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelector {
	public static void main(String[] args) throws Throwable
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1");
		driver.manage().window().maximize();
		
		//syntax1:-[Attributename='AttributeValue']
//		driver.findElement(By.cssSelector("[data-test='username']")).sendKeys("standard_user");
//		driver.findElement(By.cssSelector("[data-test='password']")).sendKeys("secret_sauce");
//		driver.findElement(By.cssSelector("[type='submit']")).click();
//		]
		//syntax2:-html tag[Attributename='AttributeValue'
//		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("secret_sauce");

		//syntax3:-id attribute:#AttributeValue(shortcut symbol in css selector for id selector)
		driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		//syntax4:-#..>htmltagAttributeValue(shortcut symbol in css selector for id selector)
		driver.findElement(By.cssSelector("input#password")).sendKeys("secret_sauce");

		//syntax5:-..>.AttributeValue(shortcut symbol in css selector for className attribute)
		driver.findElement(By.cssSelector(".btn_action")).click();
		//syntax6:-htmltag.AttributeValue(shortcut symbol in css selector for className attribute)
		driver.findElement(By.cssSelector("input.btn_action")).click();



}
}