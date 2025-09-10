package PopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameEx3 {
	public static void main(String[] args) throws Throwable
	{
	
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/nested_frames");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//		driver.switchTo().frame("frame-top");
//		driver.switchTo().frame("frame-left");
//		String leftframe=driver.findElement(By.xpath("//body[contains(text(),'LEFT')]")).getText();
//		System.out.println(leftframe);
		
//
		driver.switchTo().frame("frame-top");
		driver.switchTo().frame("frame-left");
		String leftframe=driver.findElement(By.xpath("//body[contains(text(),'LEFT')]")).getText();
		System.out.println(leftframe);
		
		driver.switchTo().parentFrame();
		driver.switchTo().frame("frame-middle");
		String middleframes=driver.findElement(By.xpath("//div[(text()='MIDDLE')]")).getText();
		System.out.println(middleframes);
		
//		driver.switchTo().parentFrame();
//		driver.switchTo().parentFrame();
		//OR
		driver.switchTo().defaultContent();
		driver.switchTo().frame("frame-bottom");
		String bottomframes=driver.findElement(By.xpath("//body[contains(text(),'BOTTOM')]")).getText();
		System.out.println(bottomframes);
		
		
//		
//		driver.switchTo().frame("frame-top");
//		driver.switchTo().frame("frame-right");
//		String rightframe=driver.findElement(By.xpath("//body[contains(text(),'RIGHT')]")).getText();
//		System.out.println(rightframe);


}
}