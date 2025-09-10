package PopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameEx2 {
	public static void main(String[] args) throws Throwable
	{
	
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Frames.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//handling iframes
		//case:1 switching frame using index
//		driver.switchTo().frame(0);
//		driver.findElement(By.cssSelector("[type='text']")).sendKeys("ghg");
//		
		//case:2 switching frame using id attributE
//		driver.switchTo().frame("singleframe");
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("heloo");
//		
		
		//case:3 switching frame using name attribute
//		driver.switchTo().frame("SingleFrame");
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("hIIIIIIII");
		
		WebElement frameEle=driver.findElement(By.xpath("//iframe[@id='singleframe']"));
		driver.switchTo().frame(frameEle);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Poornima");
		
		

		
	
}
}