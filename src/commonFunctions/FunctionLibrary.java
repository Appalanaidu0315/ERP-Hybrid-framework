package commonFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import utilities.PropertyFileUtile;

public class FunctionLibrary {

	
	public static WebDriver driver;
	
	public static WebDriver startBrowser() throws Throwable
	{
		
		if(PropertyFileUtile.getValueForKey("Browser").equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			
		}else if(PropertyFileUtile.getValueForKey("Broser").equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
			
		}else
		{
			System.out.println("browser not found");
		}
		return driver;
	}
	public static void appUrl(WebDriver driver) throws Throwable
	{
		driver.get(PropertyFileUtile.getValueForKey("Url"));
		
	}
	public static void waitForElement(WebDriver driver,String LocatorType,String LocatorValue,String TestData)
	{
		WebDriverWait mywait = new WebDriverWait(driver, Integer.parseInt(TestData));
		if(LocatorType.equalsIgnoreCase("name"))
		{
			mywait.until(ExpectedConditions.visibilityOfElementLocated(By.name(LocatorValue)));
		}
		else if(LocatorType.equalsIgnoreCase("xpath"))
		{
			mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(LocatorValue)));

		}
		else if(LocatorType.equalsIgnoreCase("id"))
		{
			mywait.until(ExpectedConditions.visibilityOfElementLocated(By.id(LocatorValue)));

		}else
		{
			System.out.println("anable to excute waitfor element method");
		}
		
	}
	public static void typeAction(WebDriver driver,String LocatorType,String LocatorValue,String TestData)
	{
		if(LocatorType.equalsIgnoreCase("name"))
		{
			driver.findElement(By.name(LocatorValue)).clear();
			driver.findElement(By.name(LocatorValue)).sendKeys(TestData);
		}
		else if(LocatorType.equalsIgnoreCase("xpath"))
		{
			driver.findElement(By.xpath(LocatorValue)).clear();
			driver.findElement(By.xpath(LocatorValue)).sendKeys(TestData);
		}
		else if(LocatorType.equalsIgnoreCase("id"))
		{
			driver.findElement(By.id(LocatorValue)).clear();
			driver.findElement(By.id(LocatorValue)).sendKeys(TestData);
		}
		else
		{
			System.out.println("Type Action Unable to execute");
		}
	}
	public static void clickAction(WebDriver driver,String LocatorType,String LocatorValue)
	{
		if(LocatorType.equalsIgnoreCase("name"))
		{
			driver.findElement(By.name(LocatorValue)).click();
		}
		else if(LocatorType.equalsIgnoreCase("xpath"))
		{
			driver.findElement(By.xpath(LocatorValue)).click();
		}
		else if(LocatorType.equalsIgnoreCase("id"))
		{
			driver.findElement(By.id(LocatorValue)).sendKeys(Keys.ENTER);
		}else
		{
			System.out.println("unable to excute click action method");
		}
	}
	public static void validateTitle(WebDriver driver, String ExpectedTitle)
	{
		String ActualTitle = driver.getTitle();
		try {
		Assert.assertEquals(ExpectedTitle, ActualTitle, "Title not matching");
		}catch(Throwable t)
		{
			System.out.println(t.getMessage());
		}
	}

	public static void closeBrowser(WebDriver driver)
	{
		driver.close();
	}
}

