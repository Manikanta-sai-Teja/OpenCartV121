package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginPage extends BaseClass{
	
	@Test(groups= {"Sanity","Master"})
	public void verify_Login() {
			logger.info("******Starting TC002_LoginPage*******");
			try {
			//HomePage
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();
			
			//LoginPage
			LoginPage lp=new LoginPage(driver);
			lp.setEmail(p.getProperty("Email"));
			lp.setPassword(p.getProperty("Password"));
			lp.clickLogin();
			
			//MyAccount
			MyAccountPage mac=new MyAccountPage(driver);
			boolean txtmessage=mac.isMyAccountExists();
			
			Assert.assertEquals(txtmessage,true,"Login failed");
		}
		catch(Exception e) {
			Assert.fail();
		}
			logger.info("*****finished TC002_LoginPage****");
	}
	

}
