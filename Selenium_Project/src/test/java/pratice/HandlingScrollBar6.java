package pratice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingScrollBar6 {
	public static void main(String[] args) throws Throwable 
	{
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com");
	driver.manage().window().maximize();
	
//	WebElement ele=driver.findElement(By.linkText("Instagram"));
//	System.out.println(ele.getLocation().getX());
//	System.out.println(ele.getLocation().getY());
//	JavascriptExecutor js=(JavascriptExecutor)driver;
//	js.executeScript("window.scrollBy(1049,787)");
//	ele.click();
	//or
	
	WebElement ele=driver.findElement(By.linkText("Instagram"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollInToView",ele);
	ele.click();

}
}