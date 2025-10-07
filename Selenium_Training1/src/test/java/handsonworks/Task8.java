package handsonworks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Task8 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\\\Softwares\\\\chromedriver-win64\\\\chromedriver-win64");
		WebDriver driver=new ChromeDriver();
		driver.get("https://salesdemo.maintwiz.in/");
	
		driver.manage().window().maximize();
		driver.findElement(By.id("login-username")).sendKeys("Subburaj");
		driver.findElement(By.id("login-password")).sendKeys("Maintwiz@24");
		driver.findElement(By.xpath("//span[text()=\"Login\"]")).click();
		Thread.sleep(4000);
	   driver.findElement(By.xpath("//span[text()='Assets']")).click();
	   Thread.sleep(4000);
	   driver.findElement(By.xpath("(//i[@class='fa fa-plus-circle pull-right'])[2]")).click();
	   
	   driver.findElement(By.name("eqpm_name")).sendKeys("tyre");
	   WebElement dropdown_select=driver.findElement(By.name("eqpm_grouping"));
	   Thread.sleep(4000);
	   Select s1=new Select(dropdown_select);
	    s1.selectByIndex(2);
	    Thread.sleep(2000);
	    driver.findElement(By.id("eqpm_description")).sendKeys("nothing");
	    driver.findElement(By.name("eqpm_code")).sendKeys("4000");
	   WebElement dropdown_select1= driver.findElement(By.name("eqpm_asserttype_code"));
	   Select s2=new Select(dropdown_select1);
	   s2.selectByIndex(4);
	   WebElement dropdown_select2= driver.findElement(By.name("eqpm_equipmenttype"));
	   Select s3=new Select(dropdown_select2);
	   s3.selectByIndex(4);


}
}
