package rahulshettyacademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import rahulshettyacademy.pageobjects.LandingPage;

public class BaseTest {
	public WebDriver driver;
	public LandingPage landingPage;

	public WebDriver initializeDriver() throws IOException {

		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")
				+ "./src//main//java//rahulshettyacademy//resources/GlobalData.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String browserName =System.getProperty("browser") !=null ? System.getProperty("browser") :prop.getProperty("browser");
		 
		
		
		switch (browserName) {
		case "chromeheadless": {
			ChromeOptions option=new ChromeOptions();
			option.addArguments("headless");//to make the test run headless
			driver = new ChromeDriver(option);
			break;
		}
		case "firefox": {
			driver = new FirefoxDriver();
			break;
		}
		case "edge":
			driver = new EdgeDriver();
		}
		
		if(browserName.equals("chrome")) {
			driver=new ChromeDriver();
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException {
		driver = initializeDriver();
		landingPage = new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
	}

	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
		// read json to String
		String jsonContent = FileUtils.readFileToString(new File(
				filePath),
				StandardCharsets.UTF_8);

		// String to HashMap using jackson databind
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});
		return data;

	}
	
	//to take screen shots
		public String getScreenShot(String testCaseName,WebDriver driver) throws IOException {
			TakesScreenshot ts = (TakesScreenshot)driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			System.out.println("Screen shot taken");
			File filePath=new File(System.getProperty("user.dir")+File.separator+"reports"+File.separator+testCaseName+".png");
			System.out.println("path : "+filePath);
			filePath.getParentFile().mkdir();
			System.out.println("folder created");
			FileUtils.copyFile(source, filePath);
			System.out.println("file copied");
			return System.getProperty("user.dir")+File.separator+"reports"+File.separator+testCaseName+".png";
		
		}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.quit();
	}

}
