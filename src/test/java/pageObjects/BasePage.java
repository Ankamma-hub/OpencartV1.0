package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage 
{
	//Create BasePage under "pageObjects" which includes only constructor. This will be invoked by every Page Object Class constructor (Re-usability).
	
	//Method 1
	
	WebDriver driver;
	
	public BasePage(WebDriver driver) 
	{
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
	}
}

//Method 2

/*public class BasePage 
{
     WebDriver driver;

    public BasePage(WebDriver driverValue) 
    {
        driver = driverValue; // No need for 'this'
        PageFactory.initElements(driver, this);
    }
}*/
