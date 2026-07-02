//package HybridFramework;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class Registeration {
//
//	WebDriver d1;
//
//	public Registeration(WebDriver d) {
//
//		d1 = d;
//	}
//
//	 Locators
//
//	By signupLogin = By.linkText("Signup / Login");
//
//	By user_name = By.name("name");
//
//	By email = By.xpath("//input[@data-qa='signup-email']");
//
//	By signupButton = By.xpath("//button[@data-qa='signup-button']");
//
//	By title = By.xpath("//input[@id = 'id_gender1']");
//
//	By password = By.id("password");
//
//	By days = By.id("days");
//
//	By months = By.id("months");
//
//	By years = By.id("years");
//	
//	By firstname = By.id("first_name");
//
//	By lastname = By.id("last_name");
//	
//	By address = By.id("address1");
//	
//	By state = 	By.id("state");
//			
//	By city = By.id("city");
//	
//	By zipcode = By.id("zipcode");
//	
//	By mobile = By.id("mobile_number");
//	
//	By create_acc = By.xpath("//button[@data-qa=\"create-account\"]");
//	
//	 Methods
//
//	public void signup() {
//
//		d1.findElement(signupLogin).click();
//
//	}
//
//	public void name(String name) {
//
//		d1.findElement(user_name).sendKeys(name);
//
//	}
//
//	public void email(String emailId) {
//
//		d1.findElement(email).sendKeys(emailId);
//
//	}
//
//	public void signup_button() {
//
//		d1.findElement(signupButton).click();
//
//	}
//
//	public void title() {
//
//		d1.findElement(title).click();
//
//	}
//
//	public void password(String pwd) {
//
//		d1.findElement(password).sendKeys(pwd);
//
//	}
//
//	public void dob() {
//
//		d1.findElement(days).sendKeys("29");
//
//		d1.findElement(months).sendKeys("May");
//
//		d1.findElement(years).sendKeys("2001");
//
//	}
//	
//	public void personaldetails(String first_n, String last_n, String add, String states, String cities, String pin_code, String contact_no) {
//
//		d1.findElement(firstname).sendKeys(first_n);
//
//		d1.findElement(lastname).sendKeys(last_n);
//		
//		d1.findElement(address).sendKeys(add);
//		
//		d1.findElement(state).sendKeys(states);
//		
//		d1.findElement(city).sendKeys(cities);
//		
//		d1.findElement(zipcode).sendKeys(pin_code);
//		
//		d1.findElement(mobile).sendKeys(contact_no);
//	}
//
//	
//	public void create_account_button() {
//		d1.findElement(create_acc).click();
//		// Wait for an element on the next page
//		WebDriverWait wait = new WebDriverWait(d1, Duration.ofSeconds(10));
//
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@data-qa='account-created']")));
//
//		d1.findElement(By.linkText("Continue")).click();
//	}
//	
//	
//	public void registeration_process(String name, String emailId, String pwd, String first_n, String last_n, String add, String states, String cities, String pin_code, String contact_no) 
//	{
//
//		name(name);
//
//		email(emailId);
//
//		signup_button();
//		
//		title();
//		
//		password(pwd);
//		
//		dob();
//		
//		personaldetails(first_n, last_n, add, states, cities, pin_code, contact_no);
//		
//		create_account_button();
//
//	}
//	
//}


//Optimization Code


package HybridFramework;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Registeration {

	private WebDriver driver;
	private WebDriverWait wait;

	// Constructor
	public Registeration(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Locators
	private By signupLogin = By.linkText("Signup / Login");
	private By userName = By.name("name");
	private By email = By.xpath("//input[@data-qa='signup-email']");
	private By signupButton = By.xpath("//button[@data-qa='signup-button']");
	private By title = By.id("id_gender1");
	private By password = By.id("password");

	private By days = By.id("days");
	private By months = By.id("months");
	private By years = By.id("years");

	private By firstName = By.id("first_name");
	private By lastName = By.id("last_name");
	private By address = By.id("address1");
	private By state = By.id("state");
	private By city = By.id("city");
	private By zipCode = By.id("zipcode");
	private By mobile = By.id("mobile_number");

	private By createAccount = By.xpath("//button[@data-qa='create-account']");
	private By accountCreated = By.xpath("//h2[@data-qa='account-created']");
	private By continueButton = By.linkText("Continue");

	// Common Methods
	private void click(By locator) {
		driver.findElement(locator).click();
	}

	private void type(By locator, String value) {
		driver.findElement(locator).clear();
		driver.findElement(locator).sendKeys(value);
	}

	// Business Methods

	public void signup() {
		click(signupLogin);
	}

	public void registrationProcess(String name, String emailId, String pwd,
			String first, String last, String add,
			String stateName, String cityName,
			String pinCode, String mobileNo) {

		type(userName, name);
		type(email, emailId);
		click(signupButton);

		click(title);

		type(password, pwd);

		driver.findElement(days).sendKeys("29");
		driver.findElement(months).sendKeys("May");
		driver.findElement(years).sendKeys("2001");

		type(firstName, first);
		type(lastName, last);
		type(address, add);
		type(state, stateName);
		type(city, cityName);
		type(zipCode, pinCode);
		type(mobile, mobileNo);

		click(createAccount);

		wait.until(ExpectedConditions.visibilityOfElementLocated(accountCreated));

		click(continueButton);
	}
}