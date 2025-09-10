package pratice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseActions {
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
//		driver.get("https://www.saucedemo.com/v1");
//		driver.manage().window().maximize();
//		
//		WebElement UN = driver.findElement(By.id("user-name"));
//		WebElement PW = driver.findElement(By.id("password"));
//		WebElement Login = driver.findElement(By.id("login-button"));
//		
//		Actions act=new Actions(driver);
//		act.sendKeys(UN,"standard_user").perform();
//		act.sendKeys(PW,"secret_sauce").perform();
//		act.click(Login).perform();
		
		//or
		//act.sendKeys(UN,"standard_user").sendKeys(PW,"secret_sauce").click(Login).build().perform();
//-----------------------------------------------------------------------------------------------------------------------------
		//moveToElement()
		
//		driver.get("https://www.flipkart.com");
//		driver.manage().window().maximize();
//		
//		WebElement ele = driver.findElement(By.xpath("//span[text()='Fashion']"));
//		act.moveToElement(ele).perform();
//		
//		WebElement link = driver.findElement(By.xpath("//span[text()='Minutes']"));
//		act.contextClick(link).perform();
//		
//--------------------------------------------------------------------------------------------------------------------------------
//		
//		driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
//		driver.manage().window().maximize();
//		
//		WebElement src = driver.findElement(By.id("droppable"));
//		WebElement dest = driver.findElement(By.id("draggable"));
//		
//		Actions act=new Actions(driver);
//		act.clickAndHold(src).perform();
//		act.release(dest).perform();
		
		//or
		
		//act.clickAndHold(dest).release(src).build().perform();
		
		//act.dragAndDrop(dest,src).perform();
		
//---------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
//	driver.get("https://demo.guru99.com/test/simple_context_menu.html");
//	driver.manage().window().maximize();
//	
//	Actions act=new Actions(driver);
//	
//	WebElement click = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
//	act.doubleClick(click).perform();
	
//-------------------------------------------------------------------------------------------------------------------------------------------
		
	driver.get("https://www.makemytrip.com");
	driver.manage().window().maximize();
	
	Actions act=new Actions(driver);
	act.moveByOffset(20, 30).click().perform();
	
	
	}

}