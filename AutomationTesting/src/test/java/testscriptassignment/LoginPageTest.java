package testscriptassignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginPageTest extends Base {
  @Test
  public void usernameAndPassword() 
  {
	  LoginPage loginpagecode = new LoginPage(driver); //LoginPage - classname of code
	  loginpagecode.enterUsernameAndPassword("carol","1q2w3e4r"); //enterUsernameAndPassword- method name of mainjava method(classname- LoginPage.java)
	  loginpagecode.clickOnLoginButton();
	  //WebElement username = driver.findElement(By.xpath("//input[@id='loginform-username']"));
	  //username.sendKeys("carol");
	  //WebElement password = driver.findElement(By.xpath("//input[@id='loginform-password']"));
	 // password.sendKeys("1q2w3e4r");
	  //WebElement loginbutton = driver.findElement(By.xpath("//button[@type='submit']"));
	 // loginbutton.click();
  }
  @Test
  @Parameters({"username","password"})
  public void correctUserNameAndWrongPassword(String username, String password)
  {
	  LoginPage loginpagecode = new LoginPage(driver); //LoginPage - classname of code
	  loginpagecode.enterUsernameAndPassword(username,password); //enterUsernameAndPassword- method name of mainjava method
	  loginpagecode.clickOnLoginButton();
  }
  @Test
  public void wrongUserNameandCorrectPassword()
  {
	  LoginPage loginpagecode = new LoginPage(driver); //LoginPage - classname of code
	  loginpagecode.enterUsernameAndPassword("carol@123","1q2w3e4r"); //enterUsernameAndPassword- method name of mainjava method
	  loginpagecode.clickOnLoginButton();
  }
  @Test(dataProvider = "Credentials")
  public void wrongUserNameAndWrongPassword(String username, String Password)
  {
	  LoginPage loginpagecode = new LoginPage(driver); //LoginPage - classname of code
	  loginpagecode.enterUsernameAndPassword(username,Password); //enterUsernameAndPassword- method name of mainjava method
	  loginpagecode.clickOnLoginButton();
  }
  @DataProvider(name="Credentials")
  public Object[][] testData() // testdata is method
  {
	  Object data[][] = {{"carol1","1q2w3e4r0"}, {"carol@123","1q2w3e4r@123"}};
	  return data;
  }
}
