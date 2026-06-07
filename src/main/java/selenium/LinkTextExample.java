package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTextExample {

    public static void main(String[] args) throws InterruptedException {

    	System.setProperty("webdriver.chrome.driver",
				"C:\\drivers\\chrome-win64");    	
    	WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demo.guru99.com/test/link.html");

        Thread.sleep(2000);

        driver.findElement(By.linkText("click here")).click();

        System.out.println("Clicked using linkText()");

        Thread.sleep(2000);

        driver.navigate().back();

        Thread.sleep(2000);

        driver.findElement(By.partialLinkText("here")).click();

        System.out.println("Clicked using partialLinkText()");

        System.out.println("Program executed successfully");

        driver.quit();
    }
}