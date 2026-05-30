package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulshettyacademy.abstractcomponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {

	public WebDriver driver;

	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(css = ".mb-3")
	List<WebElement> products;
	
	By toastMessage=By.cssSelector("#toast-container");
	
	By addToCart=By.cssSelector(".card-body button:last-of-type");
	
	@FindBy(css=".ng-animating")
	WebElement spinner;

	public List<WebElement> getProductList() throws InterruptedException {
		waitForElementToDisAppear(driver.findElement(toastMessage));
		return products;
	}

	public WebElement getProductByName(String productName) throws InterruptedException {
		WebElement prod = getProductList().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null);
		return prod;
	}
	
	public void addProductToCart(String productName) throws InterruptedException {
		getProductByName(productName).findElement(addToCart).click();
		//waitForElementToAppear(toastMessage);
		waitForElementToDisAppear(spinner);
		
	}
	
	
	
	

}
