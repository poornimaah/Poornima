package PopUps;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CalendarPopup {
	public static void main(String[] args) throws Throwable
	{
	
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.makemytrip.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Actions act=new Actions(driver);
		act.moveByOffset(10, 20).click().perform();
		
		driver.findElement(By.xpath("//span[text()='Departure']")).click();
//		Robot rob=new Robot();
//		rob.keyPress(KeyEvent.VK_PAGE_DOWN);
//		rob.keyRelease(KeyEvent.VK_PAGE_DOWN);
		
//		driver.findElement(By.xpath("//div[text()='August 2025']/ancestor::div[@class='DayPicker-Month']//p[text()='28']")).click();
		
		
		//dynamic xpath
		String monthName="September 2025";
		String date="16";
		driver.findElement(By.xpath("//div[text()='"+monthName+"']/ancestor::div[@class='DayPicker-Month']//p[text()='"+date+"']")).click();
	}

}
