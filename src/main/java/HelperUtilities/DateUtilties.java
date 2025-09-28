package HelperUtilities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import io.cucumber.datatable.DataTableFormatter;

public class DateUtilties {

//	LocalDate date = LocalDate.now();
//	LocalDate newDate = date.plusDays(5);
//	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	
	public static LocalDate date;
	public static DateTimeFormatter formatter;
	
	public static LocalDate addDays(int days)
	{
		date = LocalDate.now();
		return date.plusDays(days);
	}
	
	public static String formatDate(String formatType,LocalDate date)
	{
		formatter = DateTimeFormatter.ofPattern(formatType);
		return formatter.format(date);
	}
	
}
