package sampletestcases;

import org.testng.annotations.Test;

public class NewTest {
  @Test(priority = 2)
  public void asampletest() 
  {
	  System.out.println("Hello Kitty");
  }
  @Test(priority = 1)
  public void newmethod()
  {
	  System.out.println("Good Morning");
  }
}
