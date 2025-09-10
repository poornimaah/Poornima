package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class classEX6 {
public static void main(String[] args) {
		

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();

		WebElement fontSize = driver.findElement(By.xpath("//span[text()='Mobiles & Tablets']"));
		
		System.out.println(fontSize.getCssValue("font-family"));
		
		WebElement search = driver.findElement(By.xpath("//input[@type='text']"));
		System.out.println(search.getCssValue("height"));
		
		System.out.println(fontSize.getCssValue("color"));
		
		//getAriaRole()---> it return what type of element it is(like checkbox,radio,...)
		System.out.println(search.getAriaRole());
		
		
		//getText()----> fetch the data from application to console
		//data=driver.findElement(By.)
		//getAccesibleNAme()---> same as getText()
		WebElement name = driver.findElement(By.cssSelector("[type='text']"));
		System.out.println(name.getAccessibleName());
		
		
	}



}
