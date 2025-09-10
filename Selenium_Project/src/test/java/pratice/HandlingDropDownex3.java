package pratice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropDownex3 {
	public static void main(String[] args) 
	{
		//*SelectByIndex...>index starts from 0
		//*SelectByValue
		//*SelectByVisibleText
	
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		
		//*SelectByIndex...>index starts from 0
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		WebElement dayList=driver.findElement(By.id("day"));
		Select select=new Select(dayList);
//		select.selectByIndex(9);
		select.selectByValue("30");//*SelectByValue
		select.selectByVisibleText("15");		//*SelectByVisibleText
		List<WebElement> allele =select.getOptions();
		for (WebElement opt : allele) {
			System.out.println(opt.getText());//getoptionmethod
		}
		
		WebElement dayLists=driver.findElement(By.id("month"));
		Select select1=new Select(dayLists);
		select1.selectByValue("9");
		
		WebElement dayListss=driver.findElement(By.id("year"));
		Select select2=new Select(dayListss);
		select2.selectByValue("1989");
		
		
		
		
		
	

}
}