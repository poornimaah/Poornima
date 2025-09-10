package pratice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdOWNEG4 {
	public static void main(String[] args) throws Throwable 
	{
	WebDriver driver=new ChromeDriver();
	driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html");
	driver.manage().window().maximize();
	WebElement sel = driver.findElement(By.name("Month"));
	Select select = new Select(sel);
	//to Select the values
	select.selectByIndex(1);
	Thread.sleep(1000);
	
	select.selectByValue("May");
	Thread.sleep(1000);
	
	select.selectByVisibleText("August");
	
	////to deSelect the values
//     Thread.sleep(1000);	
//	select.deselectByValue("May");
//	Thread.sleep(1000);
//	select.deselectByIndex(8);
//	select.deselectAll();
	
//	System.out.println(select.isMultiple());
//.........................................................................................................................	
//	List<WebElement> allSelected =select.getAllSelectedOptions();
//	for (WebElement ele : allSelected) {
//		System.out.println(ele.getText());
//	}
	WebElement one=select.getFirstSelectedOption();
	
	System.out.println(one.getText());
}

	

}
