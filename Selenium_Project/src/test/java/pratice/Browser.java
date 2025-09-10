package pratice;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//ChromeDriver driver=new ChromeDriver();

		WebDriver driver=new ChromeDriver();
		//method:.get()..>used to launch an application
		driver.get("https://www.swiggy.com");
		//used to fetch title of application
		String title = driver.getTitle();
//		System.out.println(title);
		//used to fetch current url of application
		String URL=driver.getCurrentUrl();
//		System.out.println(URL);
		
		//method:.getPageSource()..>fetch source code of current web page
		String source=driver.getPageSource();
		System.out.println(source);
		
		
				
		
		
		
	}

}
