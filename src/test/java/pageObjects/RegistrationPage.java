package pageObjects;

////Create Page Object Classes for RegistrationPage under pageObjects package. (These classes extends from BasePage).

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
public class RegistrationPage extends BasePage
{
	public RegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locators
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txtFirstname;
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtLastName;
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtEmail;
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txttelephone;
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtPassword;
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement txtConfirmPassword;
	@FindBy(xpath="//input[@name='agree']")
	WebElement chkAgreebox;
	@FindBy(xpath="//input[@value='Continue']")
	WebElement btnContinue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgconfirmation;
	
	//Action Methods
	
	public void setFirstName(String firstname)
	{
		txtFirstname.sendKeys(firstname);
	}

	public void setLastName(String lastname)
	{
		txtLastName.sendKeys(lastname);
	}
	public void setEmail(String email)
	{
		txtEmail.sendKeys(email);
	}
	public void setTelephone(String telephone)
	{
		txttelephone.sendKeys(telephone);
	}
	public void setPassword(String password)
	{
		txtPassword.sendKeys(password);
	}
	
	public void setConfirmPassword(String conpassword)
	{
		txtConfirmPassword.sendKeys(conpassword);
	}
	public void CheckedPolicy()
	{
		chkAgreebox.click();	
	}
	
	public void ClickContinue()
	{
		//Solution 1
		
		btnContinue.click();
		
	/*	//sol2
		
		btnContinue.submit();
				
		//sol3
				
		Actions act=new Actions(driver);
		act.moveToElement(btnContinue).click().perform();
		
		*/
	}
	
	//Message validation using try catch block
	
	public String getconfirmationmsg()
	{
		try
		{
			return (msgconfirmation.getText());
		}
		catch(Exception e)
		{
			return(e.getMessage());
		}
	}

}
