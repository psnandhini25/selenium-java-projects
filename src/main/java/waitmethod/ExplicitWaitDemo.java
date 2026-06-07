package waitmethod;

	import org.openqa.selenium.By;
    import org.openqa.selenium.WebElement;
 	import org.openqa.selenium.By;
    import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
    import org.openqa.selenium.support.ui.ExpectedConditions;
    import org.openqa.selenium.support.ui.WebDriverWait;

    import java.util.concurrent.TimeUnit;
	import io.github.bonigarcia.wdm.WebDriverManager;
	
public class ExplicitWaitDemo {
      public static void main(String[] args) {
       	     System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
       	     WebDriverManager.chromedriver().setup();
    		 ChromeDriver driver =  new ChromeDriver();
    		 WebDriverWait wait = new WebDriverWait(driver, 60);
    		 driver.get("https://www.amazon.in");
     	     driver.findElement(By.xpath("//*[text()='Continue shopping']")).click();
    		 driver.findElementByLinkText("Mobiles").click();
    		 WebElement apple = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Apple']/ancestor::label")));
//     		 WebElement apple = driver.findElement(By.xpath("//*[text()='Apple']/ancestor::label"));
//     		 wait.until(ExpectedConditions.visibilityOf(apple));
    	     System.out.println(apple.getText());
    		 apple.click();
    		 


        }
}


