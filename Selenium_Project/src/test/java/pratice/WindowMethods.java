package pratice;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowMethods {


public static void main(String[] args) throws Throwable {
	// TODO Auto-generated method stub
	//ChromeDriver driver=new ChromeDriver();

	WebDriver driver=new ChromeDriver();
	driver.get("https://www.swiggy.com");
	
	//case1:for maximizing the window
//	Options opt=driver.manage();
//	Window win=opt.window();
//	win.maximize();
	
	//cas2:for maximizing window
	driver.manage().window().maximize();
	driver.manage().window().minimize();//for minimizing the application but not closing browser
	driver.manage().window().fullscreen();//for making full screen
	//fetches the height and width of the webpage
//	Dimension size = driver.manage().window().getSize();
//	System.out.println(size.getHeight());
//	System.out.println(size.getWidth());
	
	//set the size of the web page
	Dimension dim = new Dimension(-600, 600);//Exception in thread "main" org.openqa.selenium.InvalidArgumentException: invalid argument: 'width' out of range
	driver.manage().window().setSize(dim);
	
	//fetch the position of the webpage
	Point pos = driver.manage().window().getPosition();
	System.out.println(pos.getX());
	System.out.println(pos.getY());
	
	//set the position of the webpage/window
	Point point = new Point(40, 50);
	driver.manage().window().setPosition(point);
}


	
}
