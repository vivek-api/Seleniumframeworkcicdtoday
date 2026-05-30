package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.abstractcomponents.AbstractComponent;

public class CheckOutPage extends AbstractComponent {

	public WebDriver driver;

	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	// Actions a = new Actions(driver);
	// a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select
	// Country']")), "india").build().perform();
	// driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
	// driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
	// a.click(driver.findElement(By.xpath("//a[contains(@class,'btnn')]"))).build().perform();
	@FindBy(css = "[placeholder='Select Country']")
	WebElement country;

	@FindBy(xpath = "(//button[contains(@class,'ta-item')])[2]")
	WebElement selectCountry;

	@FindBy(xpath ="//a[contains(@class,'btnn action__submit ng-star-inserted')]")
	WebElement submit;

	public void selectCountry(String countryName) {
		Actions a=actions(driver);
		a.sendKeys(country, countryName).build().perform();
		selectCountry.click();
		
	}

	public ConfirmationPage submitOrder() throws InterruptedException  {
		Actions a=actions(driver);
		a.click(submit).build().perform();
		return new ConfirmationPage(driver);
	}

}
