package Tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.awt.BufferCapabilities.FlipContents;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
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
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import DataHelpers.DataGetter;
import PageObjectModel.ConfirmationPage;
import PageObjectModel.FlightBooking;
import PageObjectModel.FlightResult;
import TestHelperForFlight.BaseTestForFlight;
import TestUtilities.RetryAnalyzer;
import io.cucumber.java.tlh.latlh;

public class BookFlight extends BaseTestForFlight {
	
	
	@Test(dataProvider = "dataSupply", retryAnalyzer = RetryAnalyzer.class)
	public void bookFlight(HashMap<String, String> data) throws InterruptedException
	{
		String pageTitleString = landingPage.getTitle();
		Assert.assertTrue(pageTitleString.equalsIgnoreCase(data.get("pageTitle")));
		landingPage.checkFlow();
		landingPage.removeHideButton();
		landingPage.formReadyToFill();
		landingPage.selectJourneyType(data.get("journeyType"));
		landingPage.selectFlighType(2);
		landingPage.selectSource(data.get("source"));
		landingPage.selectDestination(data.get("destination"));
		landingPage.addDepartDate(5, data.get("dateConversionFormat"));
		landingPage.addReturnDate(10, data.get("dateConversionFormat"));
		landingPage.selectPassenger(data.get("passengerType"), Integer.parseInt(data.get("passengerCount")));
		FlightResult flightResult =landingPage.submitForm();
		flightResult.sortByHigherToLower();
		flightResult.selectNoStopOption();
		flightResult.selectPriceRangeFromLeft(Integer.parseInt(data.get("priceRangeFromLeft")), 0);
		flightResult.selectPriceRangeFromRight(Integer.parseInt(data.get("priceRangeFromRight")), 0);
		FlightBooking flightBooking = flightResult.selectCostlyTicket();
		
		flightBooking.fillInformationFormToBookFlight(data.get("username"),data.get("lastName"),data.get("email"),data.get("phone"),data.get("address"),data.get("nationality"),data.get("country"));
		flightBooking.fillPassenger1Details(data.get("firstName1"),data.get("lastName1"),data.get("passport1"),data.get("email1"),data.get("phone1"));
		flightBooking.fillChildPassengerDetails(data.get("firstName2"), data.get("LastName2"), data.get("passport2"));
		ConfirmationPage confirmationPage = flightBooking.confirmBooking();
		confirmationPage.verifyConfirmationPageLoaded();
		String flightPrice = confirmationPage.returnFlightPrice();
		System.out.println(flightPrice);
		HashMap<String, String> passengerDetailsHashMap = confirmationPage.verifyPassengerDetails();
		Assert.assertTrue(passengerDetailsHashMap.get("PassportName1").contains(data.get("firstName1")));
		Assert.assertTrue(passengerDetailsHashMap.get("PassportName2").contains(data.get("firstName2")));
		confirmationPage.downloadTicket();
		confirmationPage.returnToLandingPage();	
	}
	
	@DataProvider
	public Object[][] dataSupply() throws IOException
	{
		List<HashMap<String, String>> dataHashMaps = DataGetter.dataGetter();
		
		return new Object[][] {{dataHashMaps.get(0)}};
	}
	

}
