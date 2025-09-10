package pratice;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BigBasketAssignment {
	public static void main(String[] args) throws Throwable {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.bigbasket.com");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("(//input[@type='text'])[2]")).sendKeys("apple");
		Thread.sleep(3000);
		List<WebElement> allele = driver.findElements(By.xpath("//span[@class='Label-sc-15v1nk5-0 QuickSearch___StyledLabel2-sc-rtz2vl-7 gJxZPQ gFDEBU']"));
		for (WebElement apple : allele) {
			System.out.println(apple.getText());
			
			if(apple.getText().contains("Fuji"))
			{
				Thread.sleep(1000);
				apple.click();
				break;
			}
			
		}
	}


}
