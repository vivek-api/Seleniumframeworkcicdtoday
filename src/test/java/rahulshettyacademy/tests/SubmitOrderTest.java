package rahulshettyacademy.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {
	//hi
	String productName = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups = "Purchase")
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {

		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("productName"));
		CartPage cartPage = productCatalogue.goTocartPage();

		Boolean match = cartPage.verifyProductDisplay(input.get("productName"));
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.goToCheckOut();
		checkOutPage.selectCountry("india");
		ConfirmationPage ConfirmationPage = checkOutPage.submitOrder();

		String confirmMessage = ConfirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		

	}

	// to verify ZARA COAT 3 is displaying in the cart page

	@Test(dependsOnMethods = { "submitOrder" })
	public void orderHistoryTest() throws InterruptedException {
		ProductCatalogue productCatalogue = landingPage.loginApplication("vivekkais94@gmail.com", "Na12....");
		OrderPage ordersPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.verifyOrdersDisplay(productName));

	}
	
	
	
	//Extent reports

	@DataProvider
	public Object[][] getData() throws IOException {

		List<HashMap<String, String>> data = getJsonDataToMap("C://Users//vivek//eclipse-workspace//sample1//seleniumframeworkdesign//src//test//java//rahulshettyacademy//data//PurchaseOrder.json");
		/*
		 * HashMap<String, String> map = new HashMap<String, String>(); map.put("email",
		 * "vivekkais94@gmail.com"); map.put("password", "Na12....");
		 * map.put("productName", "ZARA COAT 3");
		 * 
		 * HashMap<String, String> map1 = new HashMap<String, String>();
		 * map1.put("email", "vivekkais94@gmail.com"); map1.put("password", "Na12....");
		 * map1.put("productName", "ADIDAS ORIGINAL");
		 * 
		 * 
		 * return new Object[][] { { map }, { map1 } };
		 */
				
				return new Object[][] {{data.get(0)},{data.get(1)}};
	}

	/*
	 * @DataProvider public Object[][] getData() { return new Object[][]
	 * {{"vivekkais94@gmail.com","Na12....","ZARA COAT 3"},{"vivekkais94@gmail.com",
	 * "Na12....","ADIDAS ORIGINAL"}}; }
	 */

}
