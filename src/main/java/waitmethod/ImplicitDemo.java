package waitmethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.concurrent.TimeUnit;
import io.github.bonigarcia.wdm.WebDriverManager;



public class ImplicitDemo {
         public static void main(String[] args) {
        	 System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
        	 WebDriverManager.chromedriver().setup();
     		 ChromeDriver driver =  new ChromeDriver();
     		 driver.get("https://letcode.in/");
     		 driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
     		 driver.findElement(By.partialLinkText("Buy")).click();


         }
}
