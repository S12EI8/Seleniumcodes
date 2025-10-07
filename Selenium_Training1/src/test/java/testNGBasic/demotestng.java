package testNGBasic;

import javax.swing.GroupLayout.Group;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class demotestng {
	@Test(groups ="smoke")
	public void demo1_datepicker() {
		System.out.println("test1 is executed");	
		}
    @Test(groups={"regression","E2E"})
    public void demo2_jquerydatepicker() {
    	System.out.println("test 2 is executed");
    }
    
  @BeforeMethod
	  public void demo1_beforemethod() {
		  System.out.println("before method executed");
	  }
  
  @AfterMethod
    public void demo2_jqueryaftermethod() {
	  System.out.println("after method executed");
	  }
  @BeforeClass
  public void demo1_beforeclass() {
	  System.out.println("befoe the class is executed");
  }
  @AfterClass
  public void demo2_afterclass() {
	  System.out.println("after the class is executed");
  }
  @BeforeTest
  public void demo2_Beforetest() {
	  System.out.println("before the test is executed");
  }
  @AfterTest
  public void demo2_Aftertest() {
	  System.out.println("After the test is executed");
  }
  @BeforeSuite
  public void demo2_beoforesuit() {
	  System.out.println("before the suit is executed");
  }
  @AfterSuite
  public void demo2_aftersuit() {
	  System.out.println("after the suit is executed");
  }
  @BeforeGroups(groups ="smoke")
  public void beforegroup(){
	  System.out.println("execute before group");
  }
  @AfterGroups(groups= {"regression","E2E"})
  public void aftergroup() {
	  System.out.println("execute after group");
  
  
  }
}

