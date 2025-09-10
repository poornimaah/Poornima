package frameWork;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class InsertDataFromProperties {
	public static void main(String[] args) throws Throwable {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		//step1:path connection to external source
		FileInputStream fis = new FileInputStream("C:\\java\\External.properties");
		//step 2:helpsto read data from external file
		Properties pro=new Properties();
		pro.setProperty("url","https://flipkart.com");
		FileOutputStream fos = new FileOutputStream("C:\\java\\External.properties");
		pro.store(fos,"COMMONDATA");

}
}