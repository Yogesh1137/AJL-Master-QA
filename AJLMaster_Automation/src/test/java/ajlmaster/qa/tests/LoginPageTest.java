package ajlmaster.qa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import ajlmaster.qa.base.BaseSetup;
import ajlmaster.qa.pages.LoginPage;

public class LoginPageTest extends BaseSetup {

	@Test
	public void validLogintest() {

		LoginPage login = new LoginPage(driver);

		login.Login(config.getValue("username"), config.getValue("password"));

		// Verify Username

		String ActualUserName = login.verifyUserName();

		String ExpectedUserName = config.getValue("username");

		Assert.assertEquals(ActualUserName, ExpectedUserName,
				"✅ Valid Login - But Username is Missmatched: Actual Username is :" + ActualUserName);

		login.logOut();
	}

}
