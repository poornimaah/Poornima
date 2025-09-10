package pratice;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingScrollBarEg2 {
	public static void main(String[] args) throws Throwable 
	{
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.amazon.in");
	driver.manage().window().maximize();
	//scrolldown for how many times that we needed
	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	for(int i=0;i<5;i++) {
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(1000);
	}
	//scrollupfor how many times that we needed
	for(int i=0;i<5;i++) {
	 js.executeScript("window.scrollBy(0,-500)");
    Thread.sleep(1000);
     }


}
}