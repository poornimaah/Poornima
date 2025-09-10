package frameWork;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingDataFromProperties {
	public static void main(String[] args) throws Throwable {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		//step1:path connection to external source
		FileInputStream fis = new FileInputStream("C:\\java\\External.properties");
		//step:2 helps to read data from external file
		Properties pro=new Properties();
		pro.load(fis);
		String URL=pro.getProperty("url");
		
		String user = pro.getProperty("username");
		
		String pwd = pro.getProperty("password");
		driver.get(URL);
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		
		
		
		

}
}