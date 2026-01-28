package ajlmaster.qa.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import ajlmaster.qa.utils.ConfigReader;

public class BaseSetup {

	protected ConfigReader config = new ConfigReader(); // create object
	protected WebDriver driver;

	public WebDriver getDriver() {
		return driver;
	}

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(config.getValue("baseUrl"));
		System.out.println("✅ Browser launched and navigated to:" + "baseUrl");

	}

	@AfterMethod
	public void teardown() {

		driver.quit();
		System.out.println("Browser closed successfully!");

	}

}
