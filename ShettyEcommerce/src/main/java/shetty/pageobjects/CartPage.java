package shetty.pageobjects;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import shetty.abstractcomponents.AbstractComponent;

public class CartPage extends AbstractComponent{
	WebDriver driver;
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
    
    @FindBy(css=".totalRow button")
    WebElement checkoutEle;
    
    @FindBy(css=".cartSection h3")
    private List<WebElement> productTiles;
    
    public Boolean VerifyProductDisplay(String productName) {
    	Boolean match = productTiles.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
    	return match;
    }
    
    public CheckoutPage goToCheckout() {
    	waitForElementToAppear2(checkoutEle);
    	checkoutEle.click();
    	return new CheckoutPage(driver);
    }
    
}
