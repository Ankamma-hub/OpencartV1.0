package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountpage;
import testBase.BaseClass;
import utilities.DataProviders;

/*Data is valid  - login success - test pass  - logout
Data is valid -- login failed - test fail

Data is invalid - login success - test fail  - logout
Data is invalid -- login failed - test pass
*/


public class TC_03_LoginDDT extends BaseClass
{
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups="DataDriven")
	public void verify_LoginDDT(String Email,String Pwd,String ExpRes)
	{
		logger.info("***Started TC_03_LoginDDT***");
		try
		{
		
		//home Page
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//Login Page
		LoginPage lp=new LoginPage(driver);
		lp.setEmailAddress(Email);
		lp.setPassword(Pwd);
		lp.clickLogin();
		
		//My Account Page
		MyAccountpage myacc=new MyAccountpage(driver);
		boolean targetpage=myacc.isMyAccountpageExists();
		
		if(ExpRes.equalsIgnoreCase("valid"))
		{
			if(targetpage==true)
			{
				myacc.clickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		if(ExpRes.equalsIgnoreCase("Invalid"))
		{
			if(targetpage==true)
			{
				myacc.clickLogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
			
		Assert.assertEquals(targetpage, true,"Login failed");//or
		//Assert.assertTrue(targetpage);
		}
		catch(Exception e)
		{
			Assert.fail("An exception occurred: " + e.getMessage());
		}
		logger.info("***Finished TC_03_LoginDDT***");
	}

}
