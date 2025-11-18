package PAGES;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
public class CommonPage {
public WebDriver driver;  
CommonPage(WebDriver driver){
	this.driver=driver;
	PageFactory.initElements( driver,this);	
   }

}
