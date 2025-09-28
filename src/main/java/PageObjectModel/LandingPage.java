package PageObjectModel;

import java.time.LocalDate;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import HelperUtilities.AppUtilities;
import HelperUtilities.DateUtilties;
import HelperUtilities.Utilties;
import net.bytebuddy.asm.MemberSubstitution.FieldValue;

public class LandingPage extends Utilties{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void getPage(String websiteURL)
	{
		driver.get(websiteURL);
	}
	
	public String getTitle()
	{
		return driver.getTitle();
	}
	
	
	@FindBy(xpath = "//span[contains(.,'Agents')]")
	WebElement customerElementLinkElement;
	
	@FindBy(partialLinkText = "Login")
	WebElement loginButtonElement;
	
	@FindBy(css = ".logo")
	WebElement pageLogoElement;
	
	@FindBy(xpath = "//button[contains(@class,'dismiss')]")
	WebElement removeHideButtonElement;
	
	@FindBy(css = "button[data-bs-target=\"#tab-flights\"]")
	WebElement flightElement;
	
	@FindBy(css="[class*='flight_way']")
	WebElement tripElement;
	
	@FindBy(id="flight_type")
	WebElement flightTypElement;
	
	@FindBy(xpath = "//*[@name='from']")
	WebElement sourcElement;
	
	@FindBy(css = "[class*='result-option']")
	List<WebElement> arrivalElements;
	
	By sourceNamesBy = By.cssSelector("div strong");
	
	@FindBy(name = "to")
	WebElement destinationElement;
	
	@FindBy(id="flight_type")
	WebElement tripClassElement;
	
	@FindBy(id="departure")
	WebElement departureDateElement;
	
	@FindBy(id="return_date")
	WebElement returnDateElement;
	
	public void checkFlow()
	{
		customerElementLinkElement.click();
		loginButtonElement.click();
		pageLogoElement.click();
	}
	
	public void removeHideButton()
	{
		removeHideButtonElement.click();
	}
	
	public void formReadyToFill()
	{
		elementToBeClickable(flightElement);
		flightElement.click();
	}
	
	public void selectJourneyType(String journeyType)
	{
		selectDropdownByText(tripElement,journeyType);	
	}
	
	public void selectFlighType(int flighType)
	{
		selectDropdownByIndex(tripClassElement,flighType);	
	}
	
	public void selectSource(String source) throws InterruptedException
	{
		sourcElement.click();
		for(WebElement element : arrivalElements)
		{
			  	WebElement strongElement = element.findElement(sourceNamesBy);
			    System.out.println(strongElement.getText().trim());
			    if(strongElement.getText().trim().contains(source))
			    {
			    	element.click();
			    	AppUtilities.sleep(1000);
			    	break;
			    }
		}
	}
	
	public void selectDestination(String destination)
	{
		destinationElement.sendKeys(destination);
	}


	public void addDepartDate(int days,String format)
	{
		LocalDate newDate = DateUtilties.addDays(days);
		String departDateString = DateUtilties.formatDate(format, newDate);
		departureDateElement.clear();
		departureDateElement.sendKeys(departDateString);
	}
	
	public void addReturnDate(int days,String format)
	{
		LocalDate newDate = DateUtilties.addDays(days);
		String returnDate = DateUtilties.formatDate(format, newDate);
		returnDateElement.clear();
		returnDateElement.sendKeys(returnDate);
	}
	
//	int counter=1;
//	driver.findElements(By.cssSelector("a[class*='dropdown-btn travellers']:first-of-type")).get(0).click();
//	Thread.sleep(3000);
//	List<WebElement> travellers= driver.findElements(By.cssSelector("[class*='_qty']"));
//	for(WebElement travelerElement : travellers)
//	{
//		int i=1;
//		if(travelerElement.findElement(By.cssSelector("[class*='_qty'] div label strong")).getText().trim().equals("Childs"))
//		{
//			while(i<=counter) {
//			travelerElement.findElement(By.cssSelector("div div div[class='qtyInc']")).click();
//			i++;
//		}
//			break;
//	}
//	}
//	
//	driver.findElement(By.xpath("//button[@type='submit' and @id='flights-search']")).click();

	@FindBy(css="a[class*='dropdown-btn travellers']:first-of-type")
	List<WebElement> passengerButtonElement;
	
	@FindBy(css="[class*='_qty']")
	List<WebElement> travellers;
	
	By passengeTypeBy = By.cssSelector("[class*='_qty'] div label strong");
	By incrementCounterBy = By.cssSelector("div div div[class='qtyInc']");
	
	@FindBy(xpath = "//button[@type='submit' and @id='flights-search']")
	WebElement submitButtonElement;
	
	public void selectPassenger(String passengerType,int counter) throws InterruptedException
	{
		passengerButtonElement.get(0).click();
		AppUtilities.sleep(3000);
		for(WebElement travelerElement : travellers)
		{
			int i=1;
			if(travelerElement.findElement(passengeTypeBy).getText().trim().equals(passengerType))
			{
				while(i<=counter) {
				travelerElement.findElement(incrementCounterBy).click();
				i++;
			}
				break;
		}
		}
	}
	
	public FlightResult submitForm()
	{
		submitButtonElement.click();
		FlightResult flightResult = new FlightResult(driver);
		return flightResult;
	}
	
	

}
