package superclass;

import java.io.BufferedReader;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;


import utilityclasses.FileHandling;
import utilityclasses.customeException;
import utilityclasses.logUtils;

public class PropertyFileSetup 
{
	
	public static Properties property;
	private static String propertyPath="src\\test\\resources\\externalFile\\config.property";
	
	
	
	public static void loadPropertyFile() throws customeException
	{
		try
		{
			BufferedReader br=FileHandling.readFile(propertyPath);
			property=new Properties();
			property.load(br);
			
			logUtils.info("successfully read property file..");
		}
		catch (FileNotFoundException e) 
		{
			logUtils.error("Property file not found: "+e.getMessage());
			throw new customeException("property file not found: "+e.getMessage());
		}
		catch (IOException e) 
		{
			logUtils.error("IO Exception occured when read property file: "+e.getMessage());
			throw new customeException("IO Exception occured when read property file: "+e.getMessage());
		}
		catch (Exception e)
		{
			logUtils.error("unexpected error occured when read property file: "+e.getMessage());
			throw new customeException("unexpected error occured when read property file: "+e.getMessage());
		}
	}
}
