package driverFactory;

import org.openqa.selenium.WebDriver;

import commonFunctions.FunctionLibrary;
import utilities.ExcelFileUtiles;

public class DriverScript {

	WebDriver driver;
	String inputpath = "C:\\Users\\Appala naidu\\OneDrive\\Desktop\\New folder\\ERP\\TestInput\\DataEngine...xlsx";
	String outputpath ="C:\\Users\\Appala naidu\\OneDrive\\Desktop\\New folder\\ERP\\TestOutPut\\fuck.xlsx";
	
	public void startTest() throws Throwable
	{
		String Modulestatus="";
		
		ExcelFileUtiles xl = new ExcelFileUtiles(inputpath);
		for(int i=1;i<=xl.rowCount("MasterTestCases");i++)
		{
			String TCModule = xl.getCellData("MasterTestCases", i, 1);
			if(xl.getCellData("MasterTestCases", i, 2).equalsIgnoreCase("y"))
			{
				for(int j=1;j<=xl.rowCount(TCModule);j++)
				{
					String Description =xl.getCellData(TCModule, j, 0);
					String ObjectType =xl.getCellData(TCModule, j, 1);
					String LocatorType =xl.getCellData(TCModule, j, 2);
					String LocatorValue =xl.getCellData(TCModule, j, 3);
					String TestData =xl.getCellData(TCModule, j, 4);
				
					
						if(ObjectType.equalsIgnoreCase("startBrowser"))
						{
							FunctionLibrary.startBrowser();
						}
						else if(ObjectType.equalsIgnoreCase("appUrl"))
						{
							FunctionLibrary.appUrl(driver);
						}
						else if(ObjectType.equalsIgnoreCase("waitForElement"))
						{
							FunctionLibrary.waitForElement(driver, LocatorType, LocatorValue, TestData);
						}
						else if(ObjectType.equalsIgnoreCase("typeAction"))
						{
							FunctionLibrary.typeAction(driver, LocatorType, LocatorValue, TestData);
						}
						else if(ObjectType.equalsIgnoreCase("clickAction"))
						{
							FunctionLibrary.clickAction(driver, LocatorType, LocatorValue);
						}
						else if(ObjectType.equalsIgnoreCase("validateTitle"))
						{
							FunctionLibrary.validateTitle(driver, TestData);
						}
						else if(ObjectType.equalsIgnoreCase("closeBrowser"))
						{
							FunctionLibrary.closeBrowser(driver);
						}
						xl.setCelData(TCModule, j, 5, "pass", outputpath);
						Modulestatus = "True";
						
				
					Modulestatus="False";
				}
				if(Modulestatus.equalsIgnoreCase("True"))
				{
					//write as pass into master test case sheet
				xl.setCelData("MasterTestCases", i, 3, "pass", outputpath);	
				}
				if(Modulestatus.equalsIgnoreCase("False"))
				{
					//write as Fail into master test case sheet
					xl.setCelData("MasterTestCases", i, 3, "Fail", outputpath);
				}

				}
			//write as blocked into status cell in master testcase sheet
			else
			{
				xl.setCelData("MasterTestCases", i, 3, "blocked", outputpath);
				
			}
				
			}
		}
		
	}
	

