package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountpage extends BasePage
{
	public MyAccountpage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//h2[normalize-space()='My Account']")
	WebElement headerMyAcc;
	@FindBy(xpath="(//a[@class='list-group-item'][normalize-space()='Logout'])[1]")
	WebElement lnkLogout;
	
	
	public boolean isMyAccountpageExists()
	{
		try 
		{
		return(headerMyAcc.isDisplayed());
		}
		catch(Exception e)
		{
			return false;
		}

	}	
	
	public void clickLogout()//As per step 6 added logout logout
	{
		lnkLogout.click();
	}
	
}
