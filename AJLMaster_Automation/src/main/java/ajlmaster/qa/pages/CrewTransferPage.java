package ajlmaster.qa.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CrewTransferPage {

	protected WebDriver driver;
	protected WebDriverWait wait;

	public CrewTransferPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// ================= Locators =================

	// ================= Navigate to Add Employee Transfer Page =================

	private By menuBtn = By.xpath("//a[contains(@class,'sidebar-toggle')]");
	private By staffUserMgmt = By.xpath("//span[normalize-space()='Staff & User Management']");
	private By crewTransfer = By.xpath("//span[normalize-space()='Crew Transfer']");

	// ================= Select Employee Name =================

	private By addEmployeeTransferBtn = By.xpath("//button[normalize-space()='Add Employee Transfer']");
	private By employeeDropdown = By.xpath("(//span[normalize-space()='Select Crew'])");
	private By employeeSearchBox = By.xpath("//input[contains(@class,'k-textbox ng-untouched ng-pristine ng-valid')]");
	private By employeeOption = By.xpath("//li[@role='option' and contains(normalize-space(),employeename)]");

	// ================= Select Organization Unit =================

	private By organizationUnit = By.xpath("(//span[@class='k-select product-absolute'])[2]");
	private By searchorganizationUnit = By.xpath("(//input[@class='k-input'])[4]");
	private By orgnizationDropdown = By
			.xpath("//span[normalize-space()='AMTS']/preceding-sibling::span[contains(@class,'k-i-')]");
	private By checkorganizationUnit = By.xpath("//span[@data-treeindex=\"0_0_12\"]");

	private By saveForm = By.xpath("//button[@type='submit']");

	// ================= Select Department Name =================

	private By departmentNameDropDown = By.xpath(
			"//span[normalize-space()='Select Department Name']/following-sibling::span[contains(@class,'k-select')]");
	private By searchdepartmentName = By.xpath("//input[@tabindex='-1']");

	private By selectdepartmentName = By.xpath("(//li[@role='option'])[1]");

	private By reason = By.xpath("//input[@formcontrolname='reason']");

	// ================= Actions =================

	public void openAddEmployeeTransferForm() {
		wait.until(ExpectedConditions.elementToBeClickable(menuBtn)).click();
		wait.until(ExpectedConditions.elementToBeClickable(staffUserMgmt)).click();
		wait.until(ExpectedConditions.elementToBeClickable(crewTransfer)).click();
		wait.until(ExpectedConditions.elementToBeClickable(addEmployeeTransferBtn)).click();
	}

	public void selectEmployeeByName(String employeename) {

		// Open dropdown
		wait.until(ExpectedConditions.elementToBeClickable(employeeDropdown)).click();

		// Search and select employee name
		WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(employeeSearchBox));
		search.clear();
		search.sendKeys(employeename);

		wait.until(ExpectedConditions.visibilityOfElementLocated(employeeOption)).click();
	}

	public void selectorganizationUnit(String organizationunit) {

		wait.until(ExpectedConditions.elementToBeClickable(organizationUnit)).click();

		WebElement search = wait.until(ExpectedConditions.elementToBeClickable(searchorganizationUnit));
		search.clear();
		search.sendKeys(organizationunit);
		wait.until(ExpectedConditions.elementToBeClickable(orgnizationDropdown)).click();
		wait.until(ExpectedConditions.elementToBeClickable(checkorganizationUnit)).click();
		wait.until(ExpectedConditions.elementToBeClickable(saveForm)).click();
		wait.until(ExpectedConditions.elementToBeClickable(departmentNameDropDown)).click();

	}

	public void selectdepartmentName() {

		// wait.until(ExpectedConditions.elementToBeClickable(departmentNameDropDown)).click();
		wait.until(ExpectedConditions.elementToBeClickable(searchdepartmentName)).sendKeys("Maintainance");

		wait.until(ExpectedConditions.elementToBeClickable(selectdepartmentName)).click();

		wait.until(ExpectedConditions.elementToBeClickable(reason)).sendKeys("Maintainance");

		wait.until(ExpectedConditions.elementToBeClickable(saveForm)).click();

	}

}
