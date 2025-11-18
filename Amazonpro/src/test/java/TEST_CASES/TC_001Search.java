package TEST_CASES;

import java.util.Iterator;
import java.util.Set;

import org.testng.annotations.Test;

import PAGES.AddToCartPage;
import PAGES.SearchPage;
import TEST_BASE.CommonClass;

public class TC_001Search extends CommonClass {

    @Test(priority = 0)
    public void SearchTextFiled() {

        SearchPage searchpage = new SearchPage(driver);
        searchpage.SendData("shoes");

        AddToCartPage addToCartPage = new AddToCartPage(driver);
        addToCartPage.clickOnItem();

        // Get Window Handles
        Set<String> handles = driver.getWindowHandles();
        Iterator<String> it = handles.iterator();

        String parent = it.next();
        String child = it.next();

        driver.switchTo().window(child);

        addToCartPage.clickAddToCart();
        addToCartPage.clickProcessToBuy();
    }
}
