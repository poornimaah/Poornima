package pratice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Assignment {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.cssSelector("[type='text']")).sendKeys("iphone");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		List<WebElement> iphones = driver.findElements(By.cssSelector("[class='KzDlHZ']"));
		List<WebElement> iphonesprice = driver.findElements(By.cssSelector("[class='Nx9bqj _4b5DiR']"));
		//list-order of elements will be preserved
		//set-order of elements will not be preserved
		
		for(int i=0;i<iphones.size();i++)
		{
		System.out.println("iphones....>"+iphones.get(i).getText()+"iphonesprice....>"+iphonesprice.get(i).getText());
		//}
		}
//		for (WebElement all:alltext) {
//			System.out.println(all.getText());
//		}	
		}
	}


