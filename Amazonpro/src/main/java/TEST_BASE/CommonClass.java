package TEST_BASE;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class CommonClass {
public static WebDriver driver;  

@BeforeMethod
public void  LaunchBrowser( )   {
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://www.amazon.in/");
	}
@AfterMethod
	public void  TeardownBrowser() {
		
		driver.quit();
	}

}
