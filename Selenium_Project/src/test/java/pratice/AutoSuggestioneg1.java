package pratice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestioneg1 {
	public static void main(String[] args) throws Throwable 
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.bigbasket.com");
		driver.manage().window().maximize();
		driver.findElement(By.name("//input@placeholder='Search for Produvts...'])")).sendKeys("Apples");
		Thread.sleep(2000);
		List<WebElement> allSug=driver.findElements(By.xpath("//div@class=\"two-pane-results-container\"]//span"));
		for (WebElement sugg : allSug) {
			System.out.println(sugg.getText());
			Thread.sleep(2000);
			if(sugg.getText().contains("earbuds wireless")) {
				sugg.click();
			}
		}}
}
