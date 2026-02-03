package sampletestcases;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class Annotation2 {
  @Test
  public void defaultmethod() 
  {
	  System.out.println("New Year");
  }
  @BeforeClass
  public void beforeClass() 
  {
	  System.out.println("Before Class");
  }

  @AfterClass
  public void afterClass() 
  {
	  System.out.println("After Class");
  }

  @BeforeTest
  public void beforeTest() 
  {
	  System.out.println("Before Test");
  }

  @AfterTest
  public void afterTest() 
  {
	  System.out.println("After Test");
  }

}
