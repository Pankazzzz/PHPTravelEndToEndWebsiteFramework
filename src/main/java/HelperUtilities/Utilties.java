package HelperUtilities;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utilties {
	
	WebDriver driver;
	public WebDriverWait wait;
	public Select select;
	public JavascriptExecutor js;
	public Actions actions;
	
	public Utilties(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		js = (JavascriptExecutor) driver;
		actions = new Actions(driver);
	}
	
	@FindBy(xpath = "//video[@oading='lazy']")
	WebElement flightSearchLoadElement;

	public void elementToBeClickable(WebElement element)
	{
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public void visibilityOfElement(WebElement element)
	{
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void invisibilityOfElement(WebElement element)
	{
		wait.until(ExpectedConditions.invisibilityOf(element));
	}
	
	public void invisibilityOfFlightSearchLoad() throws InterruptedException
	{
		wait.until(ExpectedConditions.invisibilityOf(flightSearchLoadElement));
		AppUtilities.sleep(2000);
	}
	
	public void selectDropdownByText(WebElement element,String journeyType)
	{
		select = new Select(element);
		select.selectByVisibleText(journeyType);
	}
	
	public void selectDropdownByIndex(WebElement element,int index)
	{
		select = new Select(element);
		select.selectByIndex(index);
	}
	
	public void dragAndDropBy(WebElement element, int width, int height)
	{
		actions.dragAndDropBy(element, width,height).build().perform();
	}
	
	public void moveToElement(WebElement element)
	{
		actions.moveToElement(element).build().perform();
	}
	
	public void scrollByJS(WebElement element)
	{
		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
	}
	
}
