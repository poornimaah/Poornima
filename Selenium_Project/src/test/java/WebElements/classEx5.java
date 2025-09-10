package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class classEx5 {
	public static void main(String[] args) {
		
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		//getTagName()--> it returns the tagname of particular webelement
		WebElement name = driver.findElement(By.cssSelector("[type='text']"));
		System.out.println(name.getTagName());
		
		//getAttribute()--> it returns the attribute value of the passed attribute name, it takes the value from frontend
		WebElement value= driver.findElement(By.cssSelector("[type='text']"));
		System.out.println(value.getAttribute("type"));
		
		//getDomAttribute()---> it is same as getAttribute(), but it takes values from backend
		System.out.println(value.getDomAttribute("placeholder"));
		
		//getDomProperty()---> it used to fetch the property values of an web element
		System.out.println(name.getDomProperty("clientHeight"));
		
		
	}

}