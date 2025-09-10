package WebElements;

import java.awt.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class classEx7 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
//		driver.get("https://www.flipkart.com");
//		driver.manage().window().maximize();
//		
//		List<WebElement> allLinks = driver.findElements(By.xpath("//a"));
//		for (WebElement links : allLinks) {
//			
//			//System.out.println(links.getText());//fetches the visible text of the link
//			System.out.println(links.getAttribute("href"));//it fetches all the links
//			
//		}
		
		driver.get("https://www.makemytrip.com");
		driver.manage().window().maximize();

		java.util.List<WebElement> allLinks = driver.findElements(By.xpath("//a"));
		for (WebElement links : allLinks) {
			
			System.out.println(links.getText());//fetches the visible text of the link
			//System.out.println(links.getAttribute("href"));//it fetches all the links
			
		}
	}



}
