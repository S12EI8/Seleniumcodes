package SeleniumTraining1.Selenium_Training1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class Windowhandling {

    public static void main(String[] args) {
        // Set up WebDriver and launch the browser
        System.setProperty("Webdriver.driver.Chromedriver", "C:\\Softwares\\chromedriver-win64\\chromedriver-win64");
        WebDriver driver = new ChromeDriver();

        // Open the main website
        driver.get("https://example.com");

        // Store the main window handle
        String mainWindowHandle = driver.getWindowHandle();

        // Find and click the element that opens a new window
        WebElement newWindowButton = driver.findElement(By.id("openNewWindowButton"));
        newWindowButton.click();

        // Get all window handles
        Set<String> allWindowHandles = driver.getWindowHandles();

        // Iterate over all handles and switch to the new window
        for (String handle : allWindowHandles) {
            if (!handle.equals(mainWindowHandle)) {
                driver.switchTo().window(handle);
                System.out.println("Switched to new window: " + handle);

                // Perform actions in the new window
                WebElement someElement = driver.findElement(By.id("someElement"));
                someElement.click();

                // Close the new window
                driver.close();
                System.out.println("Closed new window: " + handle);
                break;
            }
        }

        // Switch back to the main window
        driver.switchTo().window(mainWindowHandle);
        System.out.println("Switched back to main window: " + mainWindowHandle);

        // Continue actions in the main window, if any
        // ...

        // Quit the driver
        driver.quit();
    }
}
