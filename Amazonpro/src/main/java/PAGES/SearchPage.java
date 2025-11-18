package PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchPage extends CommonPage {
    public SearchPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
    @FindBy (id="twotabsearchtextbox")
    public WebElement searchTextField;
    @FindBy (id="nav-search-submit-button")
    public WebElement searchIcon;
    
    public void SendData(String item) {
    	searchTextField.sendKeys(item);
    	searchIcon.click();
    }
}