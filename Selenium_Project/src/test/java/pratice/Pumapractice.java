package pratice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pumapractice {
	public static void main(String[] args) throws Throwable
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.in");
		driver.manage().window().maximize();
		driver.findElement(By.className("Pke_EE")).sendKeys("puma sneakers men");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		driver.findElement(By.linkText("UP Sneakers For Men")).click();
//		driver.findElement(By.className("EwE-Fa")).click();
//		driver.findElement(By.className("_2iLD__")).click();

}
}