package ajlmaster.qa.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	protected WebDriver driver;

	protected WebDriverWait Wait;

	public LoginPage(WebDriver driver) {

		this.driver = driver;
		this.Wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}

	// Locators

	private By usernameInput = By.xpath("//input[@id='UserName']");
	private By passwordInput = By.xpath("//input[@id='password']");
	private By loginButton = By.xpath("//button[normalize-space()='Login']");
	private By userNameDropdown = By.xpath("//div[contains(@class,'user-name')]");
	private By logOutBtn = By.xpath("//span[normalize-space()='Log out']");

	// Action >> Methods

	public void enterUsername(String Username) {

		Wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput)).sendKeys(Username);

	}

	public void enterPassword(String Password) {

		Wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(Password);

	}

	public void enterLoginbutton() {

		Wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
	}

	public void Login(String Username, String Password) {

		enterUsername(Username);
		enterPassword(Password);
		enterLoginbutton();
	}

	public String verifyUserName() {

		// wait until username is present and has text

		return Wait.until(ExpectedConditions.visibilityOfElementLocated(userNameDropdown)).getText().trim();
	}

	public void logOut() {

		Wait.until(ExpectedConditions.elementToBeClickable(userNameDropdown)).click();

		Wait.until(ExpectedConditions.elementToBeClickable(logOutBtn)).click();

		System.out.println("System Logout Successfully");
	}

}
