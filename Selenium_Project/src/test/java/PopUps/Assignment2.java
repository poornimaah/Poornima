package PopUps;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2 {
	public static void main(String[] args) throws Throwable {
		WebDriver driver= new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Windows.html ");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.linkText("Open New Seperate Windows")).click();
//		driver.findElement(By.cssSelector(".btn btn-primary")).click();
		driver.findElement(By.cssSelector("button.btn.btn-primary")).click();
		String main1 = driver.getWindowHandle();
		System.out.println(main1);
		
		Set<String> allWin = driver.getWindowHandles();
		System.out.println(allWin);
		for (String win : allWin) {
			
			if(!main1.equals(win))
			{
				driver.switchTo().window(win);
			}
			
		}
		
		WebElement text = driver.findElement(By.cssSelector("[class='mx-auto text-center p-4']"));
		System.out.println(text.getText());


}
}