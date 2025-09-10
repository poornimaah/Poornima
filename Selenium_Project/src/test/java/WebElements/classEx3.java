package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class classEx3 {
public static void main(String[] args) {
		
		//isDiplayed()--> To check wheather the webelement is diplayed in webpage or not
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		
		WebElement Fb_img = driver.findElement(By.xpath("//img[@alt='Facebook']"));
		
		if(Fb_img.isDisplayed())
		{
			System.out.println("Image is displayed");
		}
		else
		{
			System.out.println("image is not displayed");
		}
		
		
		//isEnabled()---> to check wheather the webelement is enabled or disabled
		
		WebElement ele = driver.findElement(By.xpath("//a[text()='Create new account']"));
		if(ele.isEnabled())
		{
			ele.click();
		}
		else
		{
			System.out.println("element is not enabled");
		}
		
		
		//isSelected()---> to check wheather the webelement is selected or not
		
		WebElement radio = driver.findElement(By.xpath("//input[@class='_8esa']"));
		radio.click();
		if(radio.isSelected())
		{
			System.out.println("radio button is selected");
		}
		else
		{
			System.out.println("radio button is not selected");
		}
	}



}
