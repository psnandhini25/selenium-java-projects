package Google;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenGoogle {

	public static void main(String[] args) throws InterruptedException {

        // Set ChromeDriver path
        System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");

        // Launch Chrome Browser
        WebDriver driver = new ChromeDriver();

        // Open Google Website
        driver.get("https://www.google.com");

        // Print message
        System.out.println("Website opened successfully");

        // Wait for 5 seconds
        Thread.sleep(5000);

        // Close Browser
        driver.quit();
    }
}