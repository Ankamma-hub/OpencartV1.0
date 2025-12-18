package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountpage;
import testBase.BaseClass;

public class TC_02_LoginTest extends BaseClass
{
	@Test(groups={"Regression","Master"})
	public void verify_Login()
	{
		logger.info("***Started TC_02_LoginTest***");
		try
		{
			//Homepage
			
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();
			
			//Loginpage
			
			LoginPage lp=new LoginPage(driver);
			lp.setEmailAddress(prop.getProperty("Email"));
			lp.setPassword(prop.getProperty("Pwd"));
			lp.clickLogin();
			
			//Myaccountpage
			
			MyAccountpage myacc=new MyAccountpage(driver);
			boolean targetpage=myacc.isMyAccountpageExists();
			
			Assert.assertEquals(targetpage, true,"Login failed");//or
			//Assert.assertTrue(targetpage);
		}
		catch(Exception e)
			{
				Assert.fail();
			}
			logger.info("***Finished TC_02_LoginTest***");
	}

}
