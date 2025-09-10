package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class classEx4 {
	public static void main(String[] args) {
		

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		
		WebElement ele = driver.findElement(By.xpath("//a[@title='Malayalam']"));
		
		System.out.println(ele.getLocation().getX());
		System.out.println(ele.getLocation().getY());
		System.out.println();
		
		
		System.out.println(ele.getSize().getHeight());
		System.out.println(ele.getSize().getWidth());
		System.out.println();
		
		//getRect()-->combination of getLocation() and getSize()
		System.out.println(ele.getRect().getX());
		System.out.println(ele.getRect().getY());
		System.out.println(ele.getRect().getHeight());
		System.out.println(ele.getRect().getWidth());
		
		

	}



}
