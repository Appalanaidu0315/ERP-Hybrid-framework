package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyFileUtile {

	public static String getValueForKey(String key) throws Throwable
	{
		Properties configPro = new Properties();
		configPro.load(new FileInputStream("C:\\Users\\Appala naidu\\OneDrive\\Desktop\\New folder\\ERP_HybridFramework\\PropertyFiles\\Environment.properties"));
		return configPro.getProperty(key);
		
		
	}
	
}
