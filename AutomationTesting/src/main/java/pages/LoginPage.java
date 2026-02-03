package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public WebDriver driver;
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "//input[@id='loginform-username']")
	WebElement username;
	@FindBy(xpath = "//input[@id='loginform-password']" )
	WebElement password;
	@FindBy(xpath = "//button[@type='submit']")
	WebElement loginbutton;
public void enterUsernameAndPassword(String usernamefield,String passwordfield)
{
	username.sendKeys(usernamefield);
	password.sendKeys(passwordfield);
}
public void clickOnLoginButton()
{
	loginbutton.click();
}
}
