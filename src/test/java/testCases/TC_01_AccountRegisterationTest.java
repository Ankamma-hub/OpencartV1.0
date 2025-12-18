package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC_01_AccountRegisterationTest extends BaseClass
{
	
	@Test(groups={"Sanity","Master"})
	public void verify_Account_Registeration()
	{
		logger.info("***** Starting TC_01_AccountRegistrationTest ****");
		logger.debug("This is a debug log message");

		try
		{
			//Homepage
			
			HomePage hp = new HomePage(driver);
			
			hp.clickMyAccount();
			logger.info("Clicked on MyAccount Link.. ");

			hp.clickRegister();
			logger.info("Clicked on Register Link.. ");
			
			//Registerationpage
			
			RegistrationPage rp = new RegistrationPage(driver);
			
			logger.info("Providing customer details...");
			rp.setFirstName(randomString().toUpperCase());
			rp.setLastName(randomString().toUpperCase());
			
			String Emailsave=(randomString().toLowerCase()+"@gmail.com");
			System.out.println("The Email ID is : "+Emailsave);
			rp.setEmail(Emailsave);
			
			rp.setTelephone(randomNumber());
			
			String password = randomAlphaNumeric();	
			System.out.println("The password is : " +password);
			rp.setPassword(password);
			rp.setConfirmPassword(password);
			
			rp.CheckedPolicy();
			rp.ClickContinue();
			
			logger.info("Validating expected message..");
			
			String confirmationmessage = rp.getconfirmationmsg();
			if(confirmationmessage.equals("Your Account Has Been Created!"))
			{
				Assert.assertTrue(true);
			}
			else
			{
				logger.error("Test failed....");
				logger.debug("Debug logs...");
				Assert.assertTrue(false);
			}
		} 
		
		catch (Exception e)
		{
			Assert.fail();
		} 
		  logger.info("***** Finished TC_01_AccountRegistrationTest *****");
		
	}
}
