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

public class FlightBooking extends Utilties{
	
	WebDriver driver;
	
	public FlightBooking(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}	


	@FindBy(name = "user[first_name]")
	WebElement firstNamElement;
	
	@FindBy(name = "user[last_name]")
	WebElement lastNameElement;
	
	@FindBy(name = "user[email]")
	WebElement emailElement;
	
	@FindBy(name = "user[phone]")
	WebElement phoneElement;
	
	@FindBy(name = "user[address]" )
	WebElement addresssElement;
	
	@FindBy(xpath = "//div[contains(@class,'nationality')]")
	WebElement nationalityElement;
	
	@FindBy(xpath = "//div[contains(@class,'country')]")
	WebElement countryElement;
	
	@FindBy(name = "first_name_1")
	WebElement firstName1Element;
	
	@FindBy(name = "last_name_1")
	WebElement lastName1Element;
	
	@FindBy(name = "passport_1")
	WebElement passport1Element;
	
	@FindBy(name = "phone_1")
	WebElement phone1eElement;
	
	@FindBy(name = "email_1")
	WebElement email1Element;
	
	@FindBy(name = "first_name_2")
	WebElement firstName2Element;
	
	@FindBy(name = "last_name_2")
	WebElement lastName2Element;
	
	@FindBy(name = "passport_2")
	WebElement passport2Element;
	
	@FindBy(id = "gateway_pay_later")
	WebElement payLaterElementElement;
	
	@FindBy(id="booking")
	WebElement bookingElementElement;
	
	@FindBy(id = "agreechb")
	WebElement agreeElementElement;
	
//	driver.findElement(By.name("user[first_name]")).sendKeys("Deno");
//	driver.findElement(By.name("user[last_name]")).sendKeys("Avyay");
//	driver.findElement(By.name("user[email]")).sendKeys("deno@gmail.com");
//	driver.findElement(By.name("user[phone]")).sendKeys("7269201982");
//	driver.findElement(By.name("user[address]")).sendKeys("deno apt c wing 415 kolkata");
//	
//	driver.findElement(By.xpath("//div[contains(@class,'nationality')]")).click();
//	Thread.sleep(2000);
//	//Bootstrap dropdown dont work with select
//	driver.findElement(By.xpath("(//span[contains(text(),'India')])[2]")).click();
//
//	driver.findElement(By.xpath("//div[contains(@class,'country')]")).click();
//	actions.moveToElement(driver.findElement(By.xpath("(//div[contains(@class,'country')]//span[contains(text(),'India')])[2]"))).build().perform();
//	driver.findElement(By.xpath("(//div[contains(@class,'country')]//span[contains(text(),'India')])[2]")).click();
//	////div[contains(@class,'country')]//span[text()='India']

//	driver.findElement(By.name("first_name_1")).sendKeys("Deno");
//	driver.findElement(By.name("last_name_1")).sendKeys("Avyay");
//	driver.findElement(By.name("passport_1")).sendKeys("123456789");
//	driver.findElement(By.name("email_1")).sendKeys("deno@moria.com");
//	driver.findElement(By.name("phone_1")).sendKeys("0000220022");
//	
//	driver.findElement(By.name("first_name_2")).sendKeys("baby");
//	driver.findElement(By.name("last_name_2")).sendKeys("Aavyay");
//	driver.findElement(By.name("passport_2")).sendKeys("122256789");
//	
//	actions.moveToElement(driver.findElement(By.id("gateway_pay_later"))).build().perform();
//	driver.findElement(By.id("gateway_pay_later")).click();
//	actions.moveToElement(driver.findElement(By.id("booking"))).build().perform();
//	driver.findElement(By.id("agreechb")).click();
//	driver.findElement(By.id("booking")).click();
	
	public void fillInformationFormToBookFlight(String username,String lastName,String email,String phone,String address,String nationality,String country)
	{
		firstNamElement.sendKeys(username); lastNameElement.sendKeys(lastName); emailElement.sendKeys(email);
		phoneElement.sendKeys(phone); addresssElement.sendKeys(address);
		
		nationalityElement.click();
		driver.findElement(By.xpath("(//span[contains(text(),'"+nationality+"')])[2]")).click();
		countryElement.click();
		moveToElement(driver.findElement(By.xpath("(//div[contains(@class,'country')]//span[contains(text(),'"+country+"')])[2]")));
		driver.findElement(By.xpath("(//div[contains(@class,'country')]//span[contains(text(),'"+country+"')])[2]")).click();
	}
	
	public void fillPassenger1Details(String firstName1,String lastName1,String passport1,String email1,String phone1)
	{
		firstName1Element.sendKeys(firstName1); lastName1Element.sendKeys(lastName1); passport1Element.sendKeys(passport1);
		email1Element.sendKeys(email1); phone1eElement.sendKeys(phone1); 
	}
	
	public void fillChildPassengerDetails(String firstName2,String LastName2,String passport2)
	{
		firstName2Element.sendKeys(firstName2); lastName2Element.sendKeys(LastName2); passport2Element.sendKeys(passport2);
	}
	
	
	public ConfirmationPage confirmBooking()
	{
		moveToElement(payLaterElementElement);
		payLaterElementElement.click();
		moveToElement(bookingElementElement);
		agreeElementElement.click();
		bookingElementElement.click();
		
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);
		return confirmationPage;
	}

	
}
