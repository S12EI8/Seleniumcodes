package com.lambdatest.pages;

import org.openqa.selenium.WebDriver;

public class basepage {
    public static WebDriver driver;
    
    public void setDriver(WebDriver driver) {
    	basepage.driver=driver;
    }
}
