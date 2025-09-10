package PomRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {


public LoginPage(WebDriver driver)
{
	PageFactory.initElements(driver, this);

}

	//Element declarations
@FindBy(xpath="//input[@placeholder='Username'")
private WebElement userTextField;
@FindBy(xpath="//input[@type='password']")
private WebElement passWordTextField;
@FindBy(xpath="//input[@type='submit']")
private WebElement loginButton;
public WebElement getUserTextField() {
	return userTextField;
}
public WebElement getPassWordTextField() {
	return passWordTextField;
}
public WebElement getLoginButton() {
	return loginButton;
}


}
