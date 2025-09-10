package pratice;




import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Lint_text{
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
//		driver.get("https://www.amazon.in");
		//driver.get("https://www.flipkart.com");
		//driver.get("https://www.saucedemo.com/v1");
		driver.manage().window().maximize();
		
		
		//Linktext
		//driver.findElement(By.linkText("MX Player")).click();
		//driver.findElement(By.linkText("Electronics")).click();
		
		//PartialLinktext
		//driver.findElement(By.partialLinkText("Today's Deals")).click();
		
		//cssSelctor
		//syntax 1:-[Attribute Name='Attribute Value']
//		driver.findElement(By.cssSelector("[data-test='username']")).sendKeys("standard_user");
//		driver.findElement(By.cssSelector("[placeholder='Password']")).sendKeys("secret_sauce");
//		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		//syntax 2:-htmltag[Attribute Name='Attribute Value']
		//driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		//syntax 3:-id attribute: #Attributevalue
		//driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		
		//syntax 4:-id attribute:htmltag#Attributevalue
		//driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		
		//syntax 5:-classname() : .attribute value
		//driver.findElement(By.cssSelector(".btn_action")).click();
		
		//syntax 6:-classname():  htmltag.attrinute value
		//driver.findElement(By.cssSelector("input.btn_action")).click();
		//xpath by visible text
		//htmltag[text()='AttributeValue']
//		driver.get("https://www.flipkart.com");
//		driver.findElement(By.cssSelector("input.btn_action")).click();
		//xpath contains attribute
		//htmltag[contains(@AttributeValue,AttributeName]
		driver.get("https://www.amazon.in");
//		driver.findElement(By.xpath("//input[contains(@placeholder,'S')]")).sendKeys("shoes for men");
		//Xpath by contains visible text
		//htmltag[contains(text(),'AttributeValue')]
//		driver.findElement(By.xpath("//span[text()='Minutes']")).click();
		
		//xpathby multiple attributes
		//synatx1://htmltag[@AttributeName='AttributeValue' and @AttributeName='AttributeValue']
//		driver.findElement(By.xpath("//input[@type='text' and @id='twotabsearchtextbox']")).sendKeys("bluetooth");
		
		
		
		
		
		
		
		
		
	}

}