package pageObjects;

//Create Page Object Classes for HomePage under pageObjects package. (These classes extends from BasePage).

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage
{
	//constructor
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}

	//Locators
	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement lnkMyAccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement lnkRegister;
	
	@FindBy(xpath="//a[normalize-space()='Login']")// as per Step no 5  login element added
	WebElement linklogin;

	//Action methods
	
	public void clickMyAccount()
	{
		lnkMyAccount.click();
	}
	
	public void clickRegister()
	{
		lnkRegister.click();
	}
	
	public void clickLogin()
	{
		linklogin.click();
	}
	
	

}