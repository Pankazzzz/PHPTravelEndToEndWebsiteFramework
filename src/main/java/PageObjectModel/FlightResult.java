package PageObjectModel;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.StructuredTaskScope.Subtask;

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

public class FlightResult extends Utilties{
	
	WebDriver driver;
	
	public FlightResult(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}	
	
	@FindBy(css= "[ng-click=\"sortFlights('desc')\"]")
	WebElement sortflightElement;
	
	@FindBy(xpath = "(//input[@name='onewayStopOptions'])[1]")
	WebElement nostopOptionElement;
	
	@FindBy(xpath = "//span[@class='irs-handle from']")
	WebElement sliderFromElement;
	
	@FindBy(xpath = "//*[@class='irs-handle to']")
	WebElement sliderToElement;
	
//	WebElement sliderFromElement = driver.findElement(By.xpath("//span[@class='irs-handle from']"));
//	WebElement sliderToElement = driver.findElement(By.xpath("//*[@class='irs-handle to']"));
//	js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", sliderFromElement);
//	wait.until(ExpectedConditions.elementToBeClickable(sliderToElement));
//	
//	Actions actions = new Actions(driver);
//
//	actions.dragAndDropBy(sliderFromElement, 50,0).build().perform();
//	actions.dragAndDropBy(sliderToElement, -10,0).build().perform();
//	

	public void sortByHigherToLower() throws InterruptedException
	{
		invisibilityOfFlightSearchLoad();
		sortflightElement.click();
	}
	
	public void selectNoStopOption()
	{
		nostopOptionElement.click();
	}
	
	public void selectPriceRangeFromLeft(int slideByLeft, int slideByRight )
	{
		scrollByJS(sliderFromElement);
		elementToBeClickable(sliderToElement);
		dragAndDropBy(sliderFromElement,slideByLeft, slideByRight);
	}
	
	public void selectPriceRangeFromRight(int slideByLeft, int slideByRight )
	{
		dragAndDropBy(sliderToElement,slideByLeft, slideByRight);
	}
	
//	wait.until(ExpectedConditions.elementToBeClickable(priceBoxElements.get(index).findElement(By.cssSelector("div div div button"))));
//	actions.moveToElement(priceBoxElements.get(index).findElement(By.cssSelector("div div div button"))).build().perform();
//	wait.until(ExpectedConditions.elementToBeClickable(priceBoxElements.get(index).findElement(By.cssSelector("div div div button"))));
//	priceBoxElements.get(index).findElement(By.cssSelector("div div div button")).click();

	
	@FindBy(css = "[class='col-12 col-md-3 text-start p-3 overflow-hidden bg-light']")
	List<WebElement> priceBoxElements;
	
	By flightPrice = By.cssSelector("div div span");
	
	By priceButtonBy = By.cssSelector("div div div button");
			
	public FlightBooking selectCostlyTicket() throws InterruptedException
	{
	
		Double minValueDouble = Double.MIN_VALUE;
		int index=0;
		for(int i=0;i<priceBoxElements.size();i++)
		{
			String priceFlightString = priceBoxElements.get(i).findElement(flightPrice).getText();
			System.out.println(priceFlightString);
			if(Double.parseDouble(priceFlightString) > minValueDouble)
			{
				minValueDouble = Double.parseDouble(priceFlightString);
				index=i;
			}
		}
		System.err.println(index);
		System.out.println(minValueDouble);
		elementToBeClickable(priceBoxElements.get(index).findElement(priceButtonBy));
		moveToElement(priceBoxElements.get(index).findElement(priceButtonBy));
		AppUtilities.sleep(3000);
		elementToBeClickable(priceBoxElements.get(index).findElement(priceButtonBy));
		boolean flag = true;
		while(flag) {
			try {
				moveToElement(priceBoxElements.get(index).findElement(priceButtonBy));
				priceBoxElements.get(index).findElement(priceButtonBy).click();
				flag=false;
			}catch (Exception e) {
				// TODO: handle exception
			}
			
		}
		
		FlightBooking flightBooking = new FlightBooking(driver);
		return flightBooking;

	}
}
