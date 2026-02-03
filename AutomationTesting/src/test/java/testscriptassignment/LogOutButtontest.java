package testscriptassignment;

import org.testng.annotations.Test;

import pages.LogOutPage;
import pages.LoginPage;

public class LogOutButtontest extends Base {
  @Test
  public void clickOnCarolThomasButton() 
  {
	  LoginPage loginpage = new LoginPage(driver);
	  loginpage.enterUsernameAndPassword("carol","1q2w3e4r");
	  loginpage.clickOnLoginButton();
	  
	  LogOutPage logoutpage = new LogOutPage(driver);
	  logoutpage.clickOnCarolThomas();
	  logoutpage.clickOnLogOutButton();
  }
  
}
