package Tests;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.concurrent.StructuredTaskScope.Subtask;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.cucumber.java.tlh.latlh;
import junit.framework.Assert;

public class BookFlightStandAloneApplication {
	
	
	@Test
	public void bookFlight() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://phptravels.net/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Assert.assertTrue(driver.getTitle().equalsIgnoreCase("phptravels"));
		driver.findElement(By.xpath("//span[contains(.,'Agents')]")).click();
		driver.findElement(By.partialLinkText("Login")).click();
		driver.findElement(By.cssSelector(".logo")).click();
		driver.findElement(By.xpath("//button[contains(@class,'dismiss')]")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement flightElement = driver.findElement(By.cssSelector("button[data-bs-target=\"#tab-flights\"]"));
		wait.until(ExpectedConditions.elementToBeClickable(flightElement));
		flightElement.click();
		WebElement tripElement = driver.findElement(By.cssSelector("[class*='flight_way']"));
		Select select = new Select(tripElement);
		select.selectByVisibleText("Return");
		
		WebElement tripClass = driver.findElement(By.id("flight_type"));
		select = new Select(tripClass);
		select.selectByIndex(2);
		
		driver.findElement(By.xpath("//*[@name='from']")).click();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		List<WebElement> arrivalElements = driver.findElements(By.cssSelector("[class*='result-option']"));
		for(WebElement element : arrivalElements)
		{
			  	WebElement strongElement = element.findElement(By.cssSelector("div strong"));
			    //String text = (String) js.executeScript("return arguments[0].innerText;", strongElement);
			    System.out.println(strongElement.getText().trim());
			    if(strongElement.getText().trim().contains("Singapore"))
			    {
			    	element.click();
			    	Thread.sleep(1000);
			    	break;
			    }
		}
		
		driver.findElement(By.name("to")).sendKeys("HKT - Phuket International Airport");
		
		LocalDate date = LocalDate.now();
		LocalDate newDate = date.plusDays(5);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String departDateString = formatter.format(newDate);
		driver.findElement(By.id("departure")).clear();
		driver.findElement(By.id("departure")).sendKeys(departDateString);
		
		driver.findElement(By.id("return_date")).clear();
		driver.findElement(By.id("return_date")).sendKeys(formatter.format(date.plusDays(10)));
		
		//String displayedYearString = driver.findElement(By.xpath("(//*[@class='datepicker-days']/table[@class=' table-condensed']/thead/tr[1]/th[2])[1]")).getText();
		
		int counter=1;
		driver.findElements(By.cssSelector("a[class*='dropdown-btn travellers']:first-of-type")).get(0).click();
		Thread.sleep(3000);
		List<WebElement> travellers= driver.findElements(By.cssSelector("[class*='_qty']"));
		for(WebElement travelerElement : travellers)
		{
			int i=1;
			if(travelerElement.findElement(By.cssSelector("[class*='_qty'] div label strong")).getText().trim().equals("Childs"))
			{
				while(i<=counter) {
				travelerElement.findElement(By.cssSelector("div div div[class='qtyInc']")).click();
				i++;
			}
				break;
		}
		}
		
		driver.findElement(By.xpath("//button[@type='submit' and @id='flights-search']")).click();
		
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.xpath("//video[@oading='lazy']"))));
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("[ng-click=\"sortFlights('desc')\"]")).click();
		driver.findElement(By.xpath("(//input[@name='onewayStopOptions'])[1]")).click();
		

		WebElement sliderFromElement = driver.findElement(By.xpath("//span[@class='irs-handle from']"));
		WebElement sliderToElement = driver.findElement(By.xpath("//*[@class='irs-handle to']"));
		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", sliderFromElement);
		wait.until(ExpectedConditions.elementToBeClickable(sliderToElement));
		
		Actions actions = new Actions(driver);

		actions.dragAndDropBy(sliderFromElement, 50,0).build().perform();
		actions.dragAndDropBy(sliderToElement, -10,0).build().perform();
		
//		Thread.sleep(6000);
//		js.executeScript("arguments[0].scrollIntoView({behavior:'smooth',block:'center'});", driver.findElement(By.id("return-evening")));
//		actions.moveToElement(driver.findElement(By.id("return-evening"))).build().perform();
//		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("return-evening"))));
//		driver.findElement(By.id("return-evening")).click();

		Double maxValueDouble = Double.MIN_VALUE;
		int index=0;
		List<WebElement> priceBoxElements = driver.findElements(By.cssSelector("[class=\"col-12 col-md-3 text-start p-3 overflow-hidden bg-light\"]"));
		for(int i=0;i<priceBoxElements.size();i++)
		{
			String priceFlightString = priceBoxElements.get(i).findElement(By.cssSelector("div div span")).getText();
			System.out.println(priceFlightString);
			if(Double.parseDouble(priceFlightString) > maxValueDouble)
			{
				maxValueDouble = Double.parseDouble(priceFlightString);
				index=i;
			}
		}
		
		System.err.println(index);
		wait.until(ExpectedConditions.elementToBeClickable(priceBoxElements.get(index).findElement(By.cssSelector("div div div button"))));
		actions.moveToElement(priceBoxElements.get(index).findElement(By.cssSelector("div div div button"))).build().perform();
		wait.until(ExpectedConditions.elementToBeClickable(priceBoxElements.get(index).findElement(By.cssSelector("div div div button"))));
		priceBoxElements.get(index).findElement(By.cssSelector("div div div button")).click();
		
		driver.findElement(By.name("user[first_name]")).sendKeys("Deno");
		driver.findElement(By.name("user[last_name]")).sendKeys("Avyay");
		driver.findElement(By.name("user[email]")).sendKeys("deno@gmail.com");
		driver.findElement(By.name("user[phone]")).sendKeys("7269201982");
		driver.findElement(By.name("user[address]")).sendKeys("deno apt c wing 415 kolkata");
		
		driver.findElement(By.xpath("//div[contains(@class,'nationality')]")).click();
		Thread.sleep(2000);
		//Bootstrap dropdown dont work with select
		driver.findElement(By.xpath("(//span[contains(text(),'India')])[2]")).click();

		driver.findElement(By.xpath("//div[contains(@class,'country')]")).click();
		actions.moveToElement(driver.findElement(By.xpath("(//div[contains(@class,'country')]//span[contains(text(),'India')])[2]"))).build().perform();
		driver.findElement(By.xpath("(//div[contains(@class,'country')]//span[contains(text(),'India')])[2]")).click();
		////div[contains(@class,'country')]//span[text()='India']

		
		driver.findElement(By.name("first_name_1")).sendKeys("Deno");
		driver.findElement(By.name("last_name_1")).sendKeys("Avyay");
		driver.findElement(By.name("passport_1")).sendKeys("123456789");
		driver.findElement(By.name("email_1")).sendKeys("deno@moria.com");
		driver.findElement(By.name("phone_1")).sendKeys("0000220022");
		
		driver.findElement(By.name("first_name_2")).sendKeys("baby");
		driver.findElement(By.name("last_name_2")).sendKeys("Aavyay");
		driver.findElement(By.name("passport_2")).sendKeys("122256789");
		
		actions.moveToElement(driver.findElement(By.id("gateway_pay_later"))).build().perform();
		driver.findElement(By.id("gateway_pay_later")).click();
		actions.moveToElement(driver.findElement(By.id("booking"))).build().perform();
		driver.findElement(By.id("agreechb")).click();
		driver.findElement(By.id("booking")).click();
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//span[text()='Payment Time']"))));
		
		System.out.println(driver.findElement(By.xpath("//h5/strong")).getText());
		String refIDString= driver.findElement(By.xpath("(//tbody[1]/tr/th[2])[1]")).getText();
		System.out.println(refIDString);
		
		
		
		
		List<WebElement> passengerDetailsElements = driver.findElements(By.xpath("//small[text()='Travellers']/ancestor::p/following-sibling::table[1]/tbody/tr"));
		for(WebElement element: passengerDetailsElements)
		{
			try {
			String passengerNameString = element.findElement(By.xpath("./th[3]")).getText();
			System.out.println("PassportName "+passengerNameString);
			String passengerPassportNumber = element.findElement(By.xpath("./th[4]")).getText();
			System.out.println("PassportNumber "+passengerPassportNumber);
			}catch (Exception e) {
				// TODO: handle exception
			}
			
		}
		
		actions.moveToElement(driver.findElement(By.cssSelector("button[class*='no_print']:first-of-type"))).build().perform();
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.cssSelector("button[class*='no_print']:first-of-type"))));
		driver.findElement(By.cssSelector("button[class*='no_print']:first-of-type")).click();
		
		js.executeScript("window.scrollTo(0, 0);"); 
		driver.findElement(By.linkText("Back to Home")).click();
		
		driver.close();
		
		
	}

}
