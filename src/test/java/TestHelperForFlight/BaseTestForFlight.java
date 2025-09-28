package TestHelperForFlight;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import PageObjectModel.LandingPage;

public class BaseTestForFlight {
	
	public WebDriver driver;
	Properties properties;
	public LandingPage landingPage;
	
	public void setup() throws IOException
	{
		FileInputStream fileInputStream = new FileInputStream(System.getProperty("user.dir")+"/src/main/java/ResourceUtilities/configuration.properties");
		properties = new Properties();
		properties.load(fileInputStream);
		
		String browserNameString = properties.getProperty("browser")!=null ? properties.getProperty("browser") : "chrome"; 
		
		if(browserNameString.equalsIgnoreCase("chrome"))
		{
			ChromeOptions options = new ChromeOptions();
			Map<String, String> prefsHashMap = new HashMap<String, String>();
			prefsHashMap.put("download.default_directory", System.getProperty("user.dir")+"/DownloadedTickets/");
			options.setExperimentalOption("prefs", prefsHashMap);
			
			options.setAcceptInsecureCerts(true);
			
			driver = new ChromeDriver(options);
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	
	@BeforeMethod
	public void init() throws IOException
	{
		setup();
		landingPage = new LandingPage(driver);
		landingPage.getPage(properties.getProperty("website"));
	}
	
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException
	{
		 TakesScreenshot ts = (TakesScreenshot)driver;
		  File source = ts.getScreenshotAs(OutputType.FILE);
		  File destFile = new File(System.getProperty("user.dir") + "/ExtentReports/" + testCaseName + ".png");
		  FileHandler.copy(source, destFile);
		  return destFile.getAbsolutePath();	  
	}
	
	
	@AfterMethod
	public void closeInstance()
	{
		driver.close();
	}

}
