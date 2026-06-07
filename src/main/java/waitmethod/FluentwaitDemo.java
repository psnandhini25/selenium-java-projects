package waitmethod;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FluentwaitDemo {
	 public static void main(String[] args) {
   	     System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
   	     WebDriverManager.chromedriver().setup();
		 ChromeDriver driver =  new ChromeDriver();
		 Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				    .withTimeout(Duration.ofSeconds(30))
				    .pollingEvery(Duration.ofSeconds(5))
				    .ignoring(NoSuchElementException.class); 
		 driver.get("https://www.amazon.in");
 	     driver.findElement(By.xpath("//*[text()='Continue shopping']")).click();
		 driver.findElementByLinkText("Mobiles").click();
		 WebElement apple = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Apple']/ancestor::label")));
// 		 WebElement apple = driver.findElement(By.xpath("//*[text()='Apple']/ancestor::label"));
// 		 wait.until(ExpectedConditions.visibilityOf(apple));
	     System.out.println(apple.getText());
		 apple.click();
		 


    }
}


