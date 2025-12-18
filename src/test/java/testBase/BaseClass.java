package testBase;

//Create re-usable methods to generate random numbers and strings in BaseClass.
//Create BaseClass under testBase package and copy re-usable methods.

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;//log4j
import org.apache.logging.log4j.Logger;   //log4j
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


public class BaseClass 
{
	
	public WebDriver driver;
	public Logger logger;//Log4j
	public Properties prop;//config.properties
	
	@BeforeClass(groups={"Sanity","Regression","Master"})
	@Parameters({"os","browser"})
	
	public void setup(String os,String browsers) throws IOException
	{
		//loading config.properties file
		FileReader file=new FileReader(".//src//test//resources//config.properties");//Open the config.properties file
		prop=new Properties();//Create a Properties object
		prop.load(file);//Load all key & value pairs from the file into the Properties object

		
		//For log4j2==It creates a logger object for the current class, for print logs
		logger=LogManager.getLogger(this.getClass());
		
		
		// To run the scripts using selenium grid(for launch the browser)
		
		if(prop.getProperty("execution_env").equalsIgnoreCase("remote"))//We will pass the (execution_env)enviornment in config.properties file
		{
			DesiredCapabilities capabilities = new DesiredCapabilities();
			
			//os
			
			if(os.equalsIgnoreCase("windows"))
			{
				capabilities.setPlatform(Platform.WINDOWS);
			}
			else if(os.equalsIgnoreCase("mac"))
			{
				capabilities.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("No matching os");
				return;
			}
			
			//browser
			
			switch(browsers.toLowerCase())
			{
			case "chrome":capabilities.setBrowserName("chrome");break;
			case "edge":capabilities.setBrowserName("MicrosoftEdge");break;
			default:System.out.println("No matching browser"); return;
			}
					
			//To launch the remote webdriver
			driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),capabilities);
			
		}
		
		//for parallel testing/cross browser testing(For launching the browser)
		
		if(prop.getProperty("execution_env").equalsIgnoreCase("local"))
		{
			switch(browsers.toLowerCase())
			{
				case "chrome":driver=new ChromeDriver();break;
				case "edge":driver=new EdgeDriver();break;
				case "firefox":driver=new FirefoxDriver();break;
				default : System.out.println("Inavlid browser");return;	
			}
		}

		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(prop.getProperty("appURL"));//get the url from config properties file
		driver.manage().window().maximize();
		
	}
	
	@AfterClass(groups={"Sanity","Regression","Master"})
	public void tearDown() 
	{
		driver.quit();
	}
	
	// For Generating Random characters, Numbers and AlphaNumberics
	
	public String randomString()
	{
		String randomchar=RandomStringUtils.randomAlphabetic(6);
		return randomchar;
	}
	
	public String randomNumber()
	{
		String randomnumber=RandomStringUtils.randomNumeric(10);
		return randomnumber;
	}
	
	public String randomAlphaNumeric()
	{
		
		String randomchar=RandomStringUtils.randomAlphabetic(4);
		String randomnumber=RandomStringUtils.randomNumeric(10);
		return (randomchar+randomnumber);
		//return (randomchar+" @ "+randomnumber);
	}
	
	// To capture the screen shot and This will be used in Extent Report Manager--captureScreen(String tname)
	
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}

	

}
