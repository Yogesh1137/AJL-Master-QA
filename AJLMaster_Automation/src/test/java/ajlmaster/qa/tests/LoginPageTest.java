package ajlmaster.qa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import ajlmaster.qa.base.BaseSetup;
import ajlmaster.qa.pages.LoginPage;

public class LoginPageTest extends BaseSetup {

	@Test
	public void validLogintest() {

		LoginPage Login = new LoginPage(driver);

		Login.enterUsername(config.getValue("username"));
		Login.enterPassword(config.getValue("password"));
		Login.enterLoginbutton();

		// Verify Username

		String ActualUserName = Login.verifyUserName();

		String ExpectedUserName = config.getValue("username");

		Assert.assertEquals(ActualUserName, ExpectedUserName,
				"✅ Valid Login - But Username is Missmatched: Actual Username is :" + ActualUserName);

		Login.logOut();
	}

}
