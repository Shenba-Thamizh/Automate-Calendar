package webActions;

import java.net.MalformedURLException;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class WebElementCalendar {

	WebDriver driver = null;

	/**
	 * use this method to initialize the browser.
	 */
	public WebDriver startBrowser() throws MalformedURLException {
		// Code to Launch Browser using Zalenium in Crio workspace
		final DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setBrowserName(BrowserType.CHROME);
		driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);

		return driver;
	}

	/**
	 * use this method to open the url of an application
	 */
	public void openURL(String browserURL) {

		System.out.println("maximize the window..");
		driver.manage().window().maximize();

		System.out.println("opening website --->" + browserURL);
		driver.get(browserURL);
	}

	/**
	 * use this method to click on Calendar
	 * 
	 * @param webElement
	 */
	public void clickOnCalendar(WebElement webElement) {
		// TODO : Click on the Calendar icon
		webElement.click();
	}

	/**
	 * use this method to select year
	 * 
	 * @throws InterruptedException
	 */
	public void selectYear(String yearToSelect) throws InterruptedException {
		Thread.sleep(2000);

		// TODO : Click on year dropdown
		driver.findElement(By.xpath("//button[@aria-label='calendar view is open, switch to year view']")).click();
		Thread.sleep(2000);

		// TODO : Locate all the year value from dropdown
		List<WebElement> years = driver
				.findElements(By.xpath("//div[@class='MuiYearPicker-root css-h6iofx']//child::div"));
		Thread.sleep(3000);

		// TODO : Create a Javascript executor to scroll to particular year
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// TODO : Iterate on each year value using for each loop and if matching year is
		// found, perform click() operation
		for (WebElement year : years) {
			if (year.getText().trim().equalsIgnoreCase(yearToSelect)) {
				js.executeScript("arguments[0].scrollIntoView();", year);
				year.click();
				break;
			}
		}
	}

	/**
	 * use this method to get the month in number
	 * 
	 * @param month
	 * @return
	 * @throws ParseException
	 */
	private int getMonthIndex(String month) {
		String[] months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
		for (int i = 0; i < months.length; i++) {
			if (months[i].equalsIgnoreCase(month)) {
				return i;
			}
		}
		throw new IllegalArgumentException("Invalid month: " + month);
	}	

	/**
	 * use this method to select month
	 * 
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	public void selectMonth(String month) throws InterruptedException, ParseException {

		// TODO : Get the index of month which you want to select using getMonthIndex()
		int monthToSelect = getMonthIndex(month);

		// TODO : Get the present month present on UI using findElement()
		String presentMonth = driver.findElement(By.xpath("//div[@role='presentation']//div[@aria-live='polite']"))
				.getText();

		// TODO : Get the index of present month on UI using getMonthIndex()
		int presentMonthIndex = getMonthIndex(presentMonth);

		// TODO : Using do while loop write the logic to select expected month.
		do {
			if (presentMonthIndex <= monthToSelect) {
				driver.findElement(By.xpath("//button[@title='Next month']")).click();
				if (driver.findElement(By.xpath("//div[@role=\'presentation\']//div[@aria-live='polite']")).getText()
						.equalsIgnoreCase(month)) {
					break;
				}
				presentMonthIndex++;
			} else if (presentMonthIndex >= monthToSelect) {
				driver.findElement(By.xpath("//button[@title='Previous month']")).click();
				if (driver.findElement(By.xpath("//div[@role='presentation']//div[@aria-live='polite']")).getText()
						.equalsIgnoreCase(month)) {
					break;
				}
				presentMonthIndex--;
			}

		} while (presentMonthIndex <= 11 || presentMonthIndex >= 0);
	}

	/**
	 * use this method to select date
	 */
	public void selectDate(String dateToSelect) {
		// TODO : Locate all the dates
		List<WebElement> dates = driver
				.findElements(By.xpath("//button[contains(@class,'MuiPickersDay-dayWithMargin css-ub1r1')]"));

		// TODO : Iterate through all the dates till matching date is found
		for (WebElement date : dates) {
			if (date.getText().equalsIgnoreCase(dateToSelect)) {
				date.click();
				break;
			}
		}
	}

	/**
	 * use this method to close the current window of browser
	 */
	public void closeBrowser() {
		System.out.println("Closing the browser window");
		driver.close();
	}

	public static void main(String[] args) throws InterruptedException, MalformedURLException, ParseException {

		// Create the object of LearnCheckbox class
		WebElementCalendar calendar = new WebElementCalendar();

		// Step - 1 : Call the method startBrowser
		WebDriver driver = calendar.startBrowser();

		// Step - 2 : Call the method openURL
		calendar.openURL("https://web-locators-static-site-qa.vercel.app/Calendar");

		// WebElement calendarElement;

		// TODO : Locate and click on the calendar
		WebElement calendarElement = driver
				.findElement(By.xpath("//p[text()='Your Date of Birth']//parent::div//child::button"));
		calendar.clickOnCalendar(calendarElement);

		// TODO : Call method selectYear() and pass the year as parameter
		calendar.selectYear("2001");

		// TODO : Call method selectMonth() and pass the month as parameter
		calendar.selectMonth("September");

		// TODO : Call method selectDate() and pass the date as parameter
		calendar.selectDate("29");

		// Call the method closeBrowser
		calendar.closeBrowser();
	}

}
