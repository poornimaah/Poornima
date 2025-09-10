package pratice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingKeyBoardStrokesUsingKeys {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1");
		driver.manage().window().maximize();
//		normal approach
//		driver.findElement(By.name("user-name")).sendKeys("standard_user");
//		driver.findElement(By.name("password")).sendKeys("secret_sauce");
//		driver.findElement(By.className("btn_action")).click();
//		case:1
//		driver.findElement(By.name("user-name")).sendKeys("standard_user");
//  WebElement PASSWORD=driver.findElement(By.name("password"));
//  PASSWORD.sendKeys("secret_sauce");
//  PASSWORD.sendKeys(Keys.ENTER);
		
		//case2
//		driver.findElement(By.name("user-name")).sendKeys("standard_user");
//		driver.findElement(By.name("password")).sendKeys("secret_sauce",Keys.ENTER);
		
	
		
		//case3
		  //WebElement USERNAME=driver.findElement(By.name("user-name"));
		//  USERNAME.sendKeys("standard_user");
		//  USERNAME.sendKeys(Keys.ENTER);
		
		//case4
//		driver.findElement(By.name("user-name")).sendKeys("standard_user",Keys.TAB,"secret_sauce",Keys.ENTER);
		
		
//		 WebElement USERNAME=driver.findElement(By.name("user-name"));
//		 USERNAME.sendKeys("problem_user",Keys.CONTROL+"a");
//		 USERNAME.sendKeys(Keys.CONTROL+"c",Keys.TAB);
//		driver.findElement(By.name("password")).sendKeys(Keys.CONTROL+"v",Keys.ENTER);
		

		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
  
		
		
	}

}
