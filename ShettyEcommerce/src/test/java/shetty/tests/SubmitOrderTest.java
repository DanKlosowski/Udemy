package shetty.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import shetty.abstractcomponents.OrderPage;
import shetty.data.DataReader;
import shetty.pageobjects.CartPage;
import shetty.pageobjects.CheckoutPage;
import shetty.pageobjects.ConfirmationPage;
import shetty.pageobjects.LandingPage;
import shetty.pageobjects.ProductCatalogue;
import shetty.testcomponents.BaseTest;

public class SubmitOrderTest extends BaseTest{
    
	String productName = "ZARA COAT 3";
	
	@Test(dataProvider="getData", groups= {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException {
        ProductCatalogue productCata = landingPage.loginApplication(input.get("email"), input.get("password"));
        //List<WebElement> products = productCata.getProductList();don't think I need this but Rahul never removed it
        productCata.addProductToCart(input.get("product"));
        
        CartPage cartPage = productCata.goToCartPage();
        Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
        Assert.assertTrue(match);
        CheckoutPage checkoutPage = cartPage.goToCheckout();
        checkoutPage.selectCountry("india");
        ConfirmationPage confirmationPage=checkoutPage.SubmitOrder();
        String confirmMessage = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest() {
		ProductCatalogue productCata = landingPage.loginApplication("guild@gmail.com", "Revenant87");
		OrderPage orderPage = productCata.goToOrdersPage();
		Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
	}
	
	@DataProvider
	public Object[][] getData() throws IOException {
//		HashMap<Object,Object> map = new HashMap<Object,Object>();//without Json use this
//		map.put("email","guild@gmail.com");
//		map.put("password","Revenant87");
//		map.put("product","ZARA COAT 3");
//		
//		HashMap<Object,Object> map1 = new HashMap<Object,Object>();
//		map1.put("email","engine@gmail.com");
//		map1.put("password","Revenant87");
//		map1.put("product","ZARA COAT 3");
		
		DataReader dr = new DataReader();
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//shetty//data//PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}

}