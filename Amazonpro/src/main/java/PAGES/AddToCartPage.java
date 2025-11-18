package PAGES;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddToCartPage  extends CommonPage {

	public AddToCartPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	
	 @FindBy (css="input#add-to-cart-button")
	    public WebElement AddToCart;
	    
	 @FindBy (css="[data-feature-id='proceed-to-checkout-action']")
	 public WebElement ProcessToBuy;
	 
	 @FindBy (xpath="//h2[contains(@class,'a-size-base-plus')]")
	 List<WebElement> itemSearch;
	 
	    public void clickAddToCart() {
	    	AddToCart.click();
	   
	    }
	    public void clickProcessToBuy() {
	    	ProcessToBuy.click();
	    	
	    }
	    public void clickOnItem() {
	    	List<WebElement>list= new ArrayList<WebElement>(itemSearch);
	    	list.get(0).click();
	    }
	    
	    
	    
}
