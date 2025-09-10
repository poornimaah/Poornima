package pratice;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


//key class---->static keys
//robot class--->Non static keys

public class HandlingKeyBoardStrokesUsingKey {
	public static void main(String[] args) throws Throwable {
		WebDriver driver=new ChromeDriver();
		//driver.get("https://www.saucedemo.com/v1");
		//driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		//driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
		//driver.get("https://www.makemytrip.com");
		driver.get("https://www.flipkart.com");
		//driver.get("https://www.kayak.com");
		driver.manage().window().maximize();
		
		//normal method
//		driver.findElement(By.name("user-name")).sendKeys("standard_user");
//		driver.findElement(By.id("password")).sendKeys("secret_sauce");
//		driver.findElement(By.className("btn_action")).click();
		
		//for enter key
		//case1:(By using a variable)
//		driver.findElement(By.name("user-name")).sendKeys("standard_user");
//		WebElement password = driver.findElement(By.id("password"));
//		password.sendKeys("secret_sauce");
//		password.sendKeys(Keys.ENTER);
		
		//case2:(without using the variable in a single line)
//		driver.findElement(By.name("user-name")).sendKeys("standard_user");
//		driver.findElement(By.id("password")).sendKeys("secret_sauce",Keys.ENTER);
		
		//for tab and enter
		//driver.findElement(By.name("user-name")).sendKeys("standard_user",Keys.TAB,"secret_sauce",Keys.ENTER);
		
//		WebElement username = driver.findElement(By.name("user-name"));
//		username.sendKeys("standard_user",Keys.TAB,"secret_sauce",Keys.ENTER);
	//	
//		WebElement username = driver.findElement(By.name("user-name"));
//		username.sendKeys("standard_user",Keys.CONTROL+"a");
//		username.sendKeys(Keys.CONTROL+"c");
//		username.sendKeys(Keys.TAB,Keys.CONTROL+"v");
		
//		driver.findElement(By.name("user-name")).sendKeys("standard_user");
//		Robot robo = new Robot();
//		robo.keyPress(KeyEvent.VK_CONTROL);
//		robo.keyPress(KeyEvent.VK_A);
//		robo.keyRelease(KeyEvent.VK_CONTROL);
//		robo.keyRelease(KeyEvent.VK_A);
	//	
//		robo.keyPress(KeyEvent.VK_CONTROL);
//		robo.keyPress(KeyEvent.VK_C);
//		robo.keyRelease(KeyEvent.VK_CONTROL);
//		robo.keyRelease(KeyEvent.VK_C);
	//	
		
		//passing credentials by using action class.There are more lines of code just to login into an application 
		Actions act = new Actions(driver);
		//1.send key
//		WebElement username = driver.findElement(By.name("user-name"));
//		WebElement password = driver.findElement(By.id("password"));
//		WebElement login = driver.findElement(By.cssSelector("[type='submit']"));
//		act.sendKeys(username,"standard_user" ).perform();
//		act.sendKeys(password,"secret_sauce" ).perform();
//		act.click(login).perform();
		
		//or
		
		//optimizing the code
		//act.sendKeys(username,"standard_user" ).sendKeys(password,"secret_sauce" ).click(login).build().perform();
		
		
		//2.for rightclicking action
//		WebElement ele = driver.findElement(By.xpath("//span[text()='Fashion']"));
//		act.moveToElement(ele).perform();
//		WebElement elem = driver.findElement(By.xpath("//span[text()='Minutes']"));
//		act.contextClick(elem).perform();
		
		
		//drag and drop
//		WebElement src = driver.findElement(By.id("draggable"));
//		WebElement des = driver.findElement(By.id("droppable"));
//		act.clickAndHold(src).perform();
//		act.release(des).perform();
//		 or
//		act.clickAndHold(src).release(des).build().perform();
//		 
//		 or
//		act.dragAndDrop(src, des).perform();
		
		
		//for double clicking
//		WebElement doubleclick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
//		act.doubleClick(doubleclick).perform();
		
		//randomly clicking the action
		//act.moveByOffset(20,30 ).click().perform();
		
		
		//hangling svg(scalable vector graph) tag
		
		
		//handling sugession list
		driver.findElement(By.cssSelector("[name='q']")).sendKeys("nike");
		Thread.sleep(2000);
		List<WebElement> sug = driver.findElements(By.cssSelector("[class='_3D0G9a']"));
		for (WebElement sugg : sug) {
			System.out.println(sugg.getText());
			if(sugg.getText().contains("nike backpack")) {
				sugg.click();
			}
		}
		
		
		
		
	}
	}

