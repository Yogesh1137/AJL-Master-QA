package ajlmaster.qa.tests;

import org.testng.annotations.Test;

import ajlmaster.qa.base.BaseSetup;
import ajlmaster.qa.pages.CrewTransferPage;
import ajlmaster.qa.pages.LoginPage;

public class CrewTransferPageTest extends BaseSetup {

	@Test
	public void addEmployeeTransfer() {

		LoginPage login = new LoginPage(driver);

		login.Login(config.getValue("username"), config.getValue("password"));

		CrewTransferPage crewTransfer = new CrewTransferPage(driver);

		crewTransfer.openAddEmployeeTransferForm();
		crewTransfer.selectEmployeeByName(config.getValue("employeename"));

		crewTransfer.selectorganizationUnit(config.getValue("organizationunitname"));
		crewTransfer.selectdepartmentName();

		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
