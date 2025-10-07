package handsonworks;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class ActionsTask {

	public static void main(String[] args) throws InterruptedException, AWTException {
		System.setProperty("Webdriver.driver.Chromedriver","C:\\Softwares\\chromedriver-win64\\chromedriver-win64");
		WebDriver driver=new ChromeDriver();
//		driver.get("https://www.meesho.com/auth?redirect=https%3A%2F%2Fwww.meesho.com%2F&source=profile&entry=header&screen=HP");
//		WebElement r =driver.findElement(By.xpath("//input[@type='tel']"));
//		r.sendKeys("2356897412");
//		WebElement ref=driver.findElement(By.xpath("//button[@type='submit']"));
//		Actions ref1=new Actions(driver);
//		ref1.click(ref);
		//driver.get("https://www.lambdatest.com/selenium-playground/");
		//driver.findElement(By.linkText("Table Sort & Search")).click();
    	//driver.findElement(By.xpath("//div[@id='example_filter']//input[@type='search']")).sendKeys("Bennett");
	
		//driver.get("https://demowebshop.tricentis.com/desktops");
//		driver.get("https://demowebshop.tricentis.com/");
//		WebElement ele=driver.findElement(By.id("small-searchterms"));
//		ele.sendKeys("comp");
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//a[@id='ui-id-2']")).click();
		//int value=ele.getRect().getDimension().getHeight();
		//System.out.println(value);
		//int val2=ele.getRect().getPoint().getY();
		//System.out.println(val2);
		//System.out.println("attribute name is"+ele.getAttribute("value"));
    	//WebElement ref=driver.findElement(By.id("products-orderby"));
    	//Select re1=new Select(ref);
    	//Thread.sleep(3000);
    	//re1.selectByIndex(2);
    	//re1.selectByVisibleText("Price: High to Low");
    	//re1.selectByValue("https://demowebshop.tricentis.com/desktops?orderby=11");
    	//driver.findElement(By.cssSelector(".button-1 search-box-button")).click();
//		driver.get("https://www.google.com");
//		WebElement ref=driver.findElement(By.name("q"));
//		ref.sendKeys("infosys");
//		Thread.sleep(3000);
//		List<WebElement> ref1=driver.findElements(By.xpath("(//ul[@jsname='bw4e9b'])[2]"));
//		//System.out.println("total list is"+ref1);
//		for(WebElement ref2:ref1) {
//			System.out.println("total list is"+ref2);
//		}
//	    
//     	driver.get("https://demowebshop.tricentis.com/");
//     	driver.findElement(By.linkText("Log in")).click();
//     	WebElement ref=driver.findElement(By.id("Email"));
//     	Robot r=new Robot();
//     	r.keyPress(KeyEvent.VK_X);
//     	r.keyPress(KeyEvent.VK_Y);
//     	r.keyPress(KeyEvent.VK_Z);
//     	ref.sendKeys("@gmail.com");
//     	r.keyPress(KeyEvent.VK_TAB);
//     	driver.findElement(By.id("Password")).sendKeys("12345678");
//     	
//     	driver.findElement(By.id("RememberMe")).click();
//     	r.keyPress(KeyEvent.VK_TAB);
//     	r.keyPress(KeyEvent.VK_TAB);
//     	driver.findElement(By.xpath("//input[@class=\"button-1 login-button\"]")).click();
     	//Thread.sleep(3000);
//		//driver.quit();
//		driver.get("https://www.dream11.com/");
////		WebElement ref=driver.findElement(By.id("hamburger"));
////		ref.click();
////		driver.findElement(By.id("fch")).click();
//		driver.switchTo().frame("send-sms-iframe");
//		Robot r=new Robot();
//		r.keyPress(KeyEvent.VK_SCROLL_LOCK);
//		driver.findElement(By.name("regEmail")).sendKeys("123456789");
//		driver.findElement(By.id("regUser")).click();
//		driver.get("https://www.meesho.com/");
//		WebElement ref=driver.findElement(By.xpath("(//input[@font-size=\"16px\"])[1]"));
//		ref.sendKeys("shirt");
//	Actions a=new Actions(driver);
//		a.click(ref).perform();
//		a.contextClick(ref).perform();
//		a.moveToElement(ref).perform();
//		driver.get("https://www.flipkart.com/");
//		WebElement ref=driver.findElement(By.xpath("(//div[@class=\"_1ch8e_\"])[1]"));
		//Actions a=new Actions(driver);
//		a.moveToElement(ref).perform();
//		WebElement source=driver.findElement(By.id("strong"));
//		WebElement destiny=driver.findElement(By.id("source"));
//		a.dragAndDrop(source, destiny).perform();
//		driver.get("https://selenium08.blogspot.com/2020/02/vertical-scroll.html");
//		driver.findElement(By.xpath("//div[@class=\"vertical-menu\"]"));
//		//driver.manage().window().maximize();
//		//driver.findElement(By.xpath("//div[@class=\"vertical-menu\"]"));
//		Thread.sleep(3000);
//		Actions a=new Actions(driver);
//		a.scrollByAmount(0, 500).perform();
//		Thread.sleep(3000);
//		a.scrollByAmount(0,-500).perform();
//		Thread.sleep(3000);
		driver.get("https://in.via.com/");
		//driver.findElement(By.xpath(null))
        driver.findElement(By.id("wzrk-cancel")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("(//div[@class=\"calendar-icon\"])[1]")).click();
//		driver.findElement(By.xpath("//div[@class=\"vc-cell vc-selected-cell\"]")).click();
//		driver.findElement(By.xpath("(//span[@class="vc-month-box-head-cell"])[1]/../..//div[@class="vc-cell vc-selected-cell]"));
//				          (By.xpath("(//span[@class=\"vc-month-box-head-cell \"])[3]/../..//div[text()='18']")).click();

//		driver.get("https://selenium08.blogspot.com/2020/01/click-and-hold.html");
//		Thread.sleep(2000);
//		Actions a=new Actions(driver);
//		a.scrollByAmount(0, 400).perform();//downwards
//		Thread.sleep(2000);
//		a.scrollByAmount(0, -400).perform();//upwards
	//Thread.sleep(2000);

		
	
		
	}}


