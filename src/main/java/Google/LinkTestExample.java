package Google;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTestExample {

	public static void main(String[] args) {

        // Set ChromeDriver path
        System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Maximize browser window
        driver.manage().window().maximize();

        // Open webpage containing hyperlinks
        driver.get("https://demo.guru99.com/test/link.html");

        // Locate link using linkText() and click
        driver.findElement(By.linkText("click here")).click();

        // Navigate back to previous page
        driver.navigate().back();

        // Locate link using partialLinkText() and click
        driver.findElement(By.partialLinkText("click")).click();

        // Display confirmation message
        System.out.println("Links accessed successfully using linkText and partialLinkText methods.");

        // Close browser
        driver.quit();
    }
}