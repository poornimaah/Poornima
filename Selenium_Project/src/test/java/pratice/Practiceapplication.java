
package pratice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practiceapplication {


public static void main(String[] args) throws Throwable {
	// TODO Auto-generated method stub
	//ChromeDriver driver=new ChromeDriver();

	WebDriver driver=new ChromeDriver();
	driver.get("https://www.makemytrip.com");
	

	driver.manage().window().maximize();
	driver.manage().window().minimize();
	driver.manage().window().fullscreen();
	
}
}
