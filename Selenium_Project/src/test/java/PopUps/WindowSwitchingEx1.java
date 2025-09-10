package PopUps;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowSwitchingEx1 {
	public static void main(String[] args) throws Throwable {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.name("q")).sendKeys("iphones",Keys.ENTER);
		
		String mainid=driver.getWindowHandle();//win1
		System.out.println(mainid);
		
		driver.findElement(By.xpath("//img[@alt='Apple iPhone 16 (Black, 128 GB)']")).click();
		
		Set<String> allWin=driver.getWindowHandles();//win1,win2
		System.out.println(allWin);
		
		
		for (String win : allWin) {
			if(!mainid.equals(win)) {
				driver.switchTo().window(win);
			}
			
		}
Thread.sleep(1000);
String name=driver.findElement(By.xpath("//span[text()='Apple iPhone 16 (Black, 128 GB)']")).getText();
System.out.println(name);
}
}