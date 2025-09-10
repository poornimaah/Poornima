package frameWork;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PomRepository.LoginPage;

public class Pomimp {
	private static final CharSequence USERNAME = null;
	private static final CharSequence PASSWORD = null;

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
//		driver.get(URL);
//		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("standard_user");
//		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("secret_sauce");
//		driver.findElement(By.xpath("//input[@type='submit']")).click();

LoginPage login=new LoginPage(driver);
login.getUserTextField().sendKeys(user);
login.getPassWordTextField().sendKeys(pwd);
login.getLoginButton().click();


//implementing using business Logics
//LoginPage login1=new LoginPage(driver);
//login1.loginToApp(USERNAME,PASSWORD);

}
}
