
package pratice;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateMethod {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		//ChromeDriver driver=new ChromeDriver();

		WebDriver driver=new ChromeDriver();
		//method:.get()..>used to launch an application
		driver.get("https://www.swiggy.com");
		//to launch an application using navigate method
//		driver.navigate().to("https://www.swiggy.com");
		//to launch the application and go back to 
		Thread.sleep(2000);

		driver.navigate().back();//to navigate to previous page
		Thread.sleep(2000);//wait for 2 seconds then load
		driver.navigate().forward();//to navigate to forward page
		Thread.sleep(2000);
		driver.navigate().refresh();//refreshes the current page
	
		
		
	}

}
