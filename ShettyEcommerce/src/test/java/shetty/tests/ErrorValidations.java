package shetty.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import shetty.pageobjects.CartPage;
import shetty.pageobjects.CheckoutPage;
import shetty.pageobjects.ConfirmationPage;
import shetty.pageobjects.LandingPage;
import shetty.pageobjects.ProductCatalogue;
import shetty.testcomponents.BaseTest;
import shetty.testcomponents.Retry;

public class ErrorValidations extends BaseTest{
    
	@Test(groups= {"ErrorHandling"}, retryAnalyzer=Retry.class)
	public void LoginError() throws IOException {
        
        ProductCatalogue productCata = landingPage.loginApplication("guifgfld@gmail.com", "Revenant87");
        Assert.assertEquals("Incorrect fail email or password.",landingPage.getErrorMessage());

	}
	
	@Test
	public void ProductError() throws IOException {
		String productName = "ZARA COAT 3";
	    ProductCatalogue productCata = landingPage.loginApplication("guild@gmail.com", "Revenant87");
	    //List<WebElement> products = productCata.getProductList();don't think I need this but Rahul never removed it
	    productCata.addProductToCart(productName);
	    CartPage cartPage = productCata.goToCartPage();
	    Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
	    Assert.assertFalse(match);
	}
}
