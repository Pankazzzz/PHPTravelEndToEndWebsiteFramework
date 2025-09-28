package PageObjectModel;

import java.time.LocalDate;
import java.util.HashMap;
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

public class ConfirmationPage extends Utilties{
	
	WebDriver driver;
	
	public ConfirmationPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}	
	
	@FindBy(xpath = "//span[text()='Payment Time']")
	WebElement paymentTimElement;
	
	@FindBy(xpath = "//h5/strong" )
	WebElement confirmPagElement;
	
	@FindBy(xpath = "(//tbody[1]/tr/th[2])[1]")
	WebElement bookingAmountElement;
	
	public void verifyConfirmationPageLoaded()
	{
		visibilityOfElement(paymentTimElement);
		System.out.println(confirmPagElement.getText());
	}
	
	public String returnFlightPrice()
	{
		return bookingAmountElement.getText();
	}

	@FindBy(xpath = "//small[text()='Travellers']/ancestor::p/following-sibling::table[1]/tbody/tr")
	List<WebElement> passengerDetailsElements;
	

	By namElement = By.xpath("./th[3]");
	

	By passportNumberElement=By.xpath("./th[4]");
	
	
	
	public HashMap<String, String> verifyPassengerDetails()
	{
		HashMap<String, String> passengerDetailsDHashMap = new HashMap<String, String>();
		int i=1;
		boolean flag=false;
		for(WebElement element: passengerDetailsElements){
		
		try {	
		String passengerNameString = element.findElement(namElement).getText();
		System.out.println("PassportName "+i+" "+passengerNameString+" !");
		if(passengerNameString!=null || !passengerNameString.equals("")) {
		passengerDetailsDHashMap.put("PassportName"+i, passengerNameString);
		flag=true;
		}else {
			flag=false;
		}
		
		
		String passengerPassportNumber = element.findElement(passportNumberElement).getText();
		System.out.println("PassportNumber "+i+" "+passengerPassportNumber+" !");
		if(passengerPassportNumber!=null || !passengerPassportNumber.equals("")) {
			passengerDetailsDHashMap.put("PassportNumber"+i, passengerPassportNumber);
			flag=true;
			i++;
		}else {
			flag=false;
		}
		
			
		}catch (Exception e) {
			// TODO: handle exception
		}
		
	}
		System.out.println(passengerDetailsDHashMap);
		return passengerDetailsDHashMap;
	}

	@FindBy(css = "button[class*='no_print']:first-of-type")
	WebElement pdfButtonElement;
	
	@FindBy(linkText = "Back to Home")
	WebElement backToHomElement;
	
	public void downloadTicket()
	{
		moveToElement(pdfButtonElement);
		elementToBeClickable(pdfButtonElement);
		pdfButtonElement.click();
	}
	
	public void returnToLandingPage()
	{
		js.executeScript("window.scrollTo(0, 0);");
		backToHomElement.click();
		
	}
	
}
