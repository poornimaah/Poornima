package pratice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator2 {
	public static void main(String[] args) throws Throwable
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		//linkText()...>visibleText()
//		driver.findElement(By.linkText("MX Player")).click();
		//partailinkText()...>visibleText/partialVisibleText
		//driver.findElement(By.partiallinkText("Today's")).click();
		driver.findElement(By.partialLinkText("Deals")).click();

}
}