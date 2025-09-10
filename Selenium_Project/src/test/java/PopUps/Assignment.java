package PopUps;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class Assignment {
	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Actions act = new Actions(driver);		
		act.moveByOffset(10, 20).click().perform();
		driver.findElement(By.xpath("(//*[text()='Hotels'])[1]")).click();
		driver.findElement(By.xpath("//div[@data-cy='HotelSearchWidget_319']")).click();
		driver.findElement(By.xpath("//div[@class='gstSlctCont']")).click();
		String count = "3";
		driver.findElement(By.xpath("(//span[text()='1'])[2]/ancestor::div[@class='rmsGst']//li[text()='"+count+"']")).click();
		driver.findElement(By.xpath("//*[text()='APPLY']")).click();

}
}