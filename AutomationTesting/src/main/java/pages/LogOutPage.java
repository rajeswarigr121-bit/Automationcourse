package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogOutPage {
public WebDriver driver;

public LogOutPage(WebDriver driver)
{
	this.driver = driver;
	PageFactory.initElements(driver, this); //initElements(driver, this) - to give the elements
}
@FindBy(xpath ="//a[@class='dropdown-toggle']")
WebElement carolthomas;
@FindBy(xpath = "//a[@class='logout-btn']")
WebElement logoutbutton;

public void clickOnCarolThomas()
{
	carolthomas.click();
}
public void clickOnLogOutButton()
{
	logoutbutton.click();
}
}
