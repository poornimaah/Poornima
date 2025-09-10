package pratice;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleAmazonIphone {
	   public static void main(String[] args) throws InterruptedException {
	        WebDriver driver = new ChromeDriver();

	        driver.get("https://www.amazon.in");
	        driver.manage().window().maximize();

	        // Search iPhone
	        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iPhone", Keys.RETURN);
	        Thread.sleep(3000);

	        // Get all product titles
	        List<WebElement> iphones = driver.findElements(By.xpath("//span[@class='a-size-medium a-color-base a-text-normal']"));

	        // Print product titles (with color info from title itself)
	        for (WebElement phone : iphones) {
	            System.out.println(phone.getText());
	        }

	        driver.quit();
	    }
	}


