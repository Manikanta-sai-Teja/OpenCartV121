package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegestrationTest extends BaseClass{
			
		@Test(groups= {"Regression","Master"})
		public void verify_account_registration() {
			try {
				logger.info("starting the TC001_AccountRegestrationTest");
				
				HomePage hp=new HomePage(driver);
				hp.clickMyAccount();
				logger.info("click the account");
				
				hp.clickRegister();
				logger.info("registerd the account");
				AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
				
				logger.info("regestring the account by using details");
				
				regpage.setFirstName(randomString());
				regpage.setLastName(randomString());
				regpage.setEmail(randomString()+"@gmail.com");
				regpage.setTelephone(randomNumeric());
				
				String password=randomAlphaNumeric();
				regpage.setPassword(password);
				regpage.setConfirmPassword(password);
				
				regpage.clickPolicy();
				regpage.clickContinue();
				
				logger.info("Validating expected message");
				String confrmsg=regpage.getConfirmationMsg();
				Assert.assertEquals(confrmsg,"Your Account Has Been Created!");
			}
			catch(Exception e) {
				logger.error("Test Failed..");
				logger.debug("Debug logs...");
				Assert.fail();
				
				
			}
		}
		
}
