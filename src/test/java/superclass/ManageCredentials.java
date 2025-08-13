package superclass;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import utilityclasses.DataDriven;
import utilityclasses.ExtentReport;
import utilityclasses.customeException;
import utilityclasses.logUtils;

public class ManageCredentials 
{
	
	private static String batFilePath="";
	private static String excelpath="src\\test\\resources\\externalFile\\inputdata.xlsx";
	private static Map<Object,Object> consoleCredentials;
	private static Map<Object,Object> batCredentials;
	private static Scanner sc;
	private static Map<Object,Object> excelData;
	private static int newUserId=0;
	
	/**
	 * 
	 * @return
	 */
	public static Map<Object,Object> getCredential()
	{
		try
		{
			if(isRunningFromBat())
			{
				return getCredentialsFromBat();
			}
			else
			{
				return getCredentialsFromConsole();
			}
		}
		catch(Exception e)
		{
			logUtils.error("Exception in getCredential: " + e.getMessage());
			ExtentReport.fail("Exception in getCredential: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}
	
	/**
	 * Check Ruuning .Bat file
	 * @return
	 */
	private static boolean isRunningFromBat()
	{
	
		return System.getProperty("bat.run")!=null;
	}
	
	/**
	 * Get Credensial from .bat file
	 * @return
	 * @throws customeException
	 */
	private static Map<Object,Object> getCredentialsFromBat() throws customeException
	{
		batCredentials = new HashMap<>();  

	    String isUser = System.getProperty("isNewUser");
	    if (isUser == null) 
	    {
	        throw new customeException("Missing system property: isNewUser");
	    }

	    if (isUser.equalsIgnoreCase("yes")) 
	    {
	        String username = System.getProperty("username");
	        String password = System.getProperty("password");
	        String skills = System.getProperty("skills");
	        String exe = System.getProperty("experience");

	        batCredentials.put("username", username);
	        batCredentials.put("password", password);
	        batCredentials.put("skills", skills);
	        batCredentials.put("experience", exe);

	        // Save to Excel
	        boolean flag = UpdateRecordInExcelsheet(batCredentials);
	        if(!flag) 
	        {
	            throw new customeException("New Record does not updated from BAT");
	        }

	        // Read back saved data by newUserId
	        return getDataFromExcelSheet(String.valueOf(newUserId));
	    } 
	    else if (isUser.equalsIgnoreCase("no"))
	    {
	        String userId = System.getProperty("userid");
	        return getDataFromExcelSheet(userId);
	    } 
	    else 
	    {
	        throw new customeException("Invalid input for isNewUser in BAT");
	    }

	}

	/**
	 * Get Credensial from console
	 * @return
	 * @throws customeException
	 */
	private static Map<Object,Object> getCredentialsFromConsole() throws customeException
	{
		sc=new Scanner(System.in);
		
		try 
		{
			System.out.println("Welcome to Naukri Automation!");
			System.out.println("Are you new user? (yes/no)");
			String isNewUser=sc.nextLine();

			if(isNewUser.equalsIgnoreCase("yes"))
			{
				consoleCredentials=handleNewUser();
				boolean flag=UpdateRecordInExcelsheet(consoleCredentials);
				if(flag==false)
				{
					throw new customeException("New Record does not updated");
				}
				System.out.print("Enter user ID: ");
				String userId = sc.nextLine();
				if (userId.isEmpty())
				{
					throw new customeException("User ID is empty");
				}
				return getDataFromExcelSheet(userId);
				
			}
			else if(isNewUser.equalsIgnoreCase("no"))
			{
				return handleExistingUser();
			}
			else 
			{
				throw new customeException("Invalid input, expected 'yes' or 'no'");
			}
			

		} 
		catch (Exception e) 
		{
			throw new customeException("Unable to handle console credentials");
		}
		
	}

	/**
	 * Handel New user data
	 * @return
	 */
	private static Map<Object,Object> handleNewUser()
	{
		Scanner sc=new Scanner(System.in);
		consoleCredentials=new HashMap<>();


		System.out.println("Please enter your details: ");
		System.out.print("Username: ");
		consoleCredentials.put("username", sc.nextLine());

		System.out.print("Password:");
		consoleCredentials.put("password",sc.nextLine());

		System.out.print("Skills:");
		consoleCredentials.put("skills",sc.nextLine());

		System.out.print("Experience:");
		consoleCredentials.put("experience",sc.nextLine());

		return consoleCredentials;
		
	}
	
	/**
	 * Handle Exiting user 
	 * @return
	 * @throws customeException
	 */
	private static Map<Object, Object> handleExistingUser() throws customeException
	{
		System.out.print("Enter user ID: ");
		String userid = sc.nextLine();
		if (userid.isEmpty())
		{
			throw new customeException("User ID is empty");
		}
		return getDataFromExcelSheet(userid);
	}
	
	/**
	 * Get Existing user credential as per matching user id
	 * @return
	 * @throws customeException
	 */
	private static Map<Object,Object> getExistingCredential() throws customeException
	{
		sc=new Scanner(System.in);
		
		System.out.println("Enter user id:");
		String userId=sc.next();
		
		if(userId.isEmpty())
		{
			logUtils.error("User id is empty");
			ExtentReport.fail("User id is empty");
			throw new customeException("User id is empty");
		}
		return getDataFromExcelSheet(userId);
	}

	/**
	 * Get data from Excel Sheet
	 * @param userid
	 * @return
	 * @throws customeException
	 */
	private static Map<Object,Object> getDataFromExcelSheet(String userid) throws customeException
	{
		try 
		{
			Object[][] data=DataDriven.readData(excelpath,"LoginCredentials");
			excelData=new HashMap<>();
			
			if(data==null)
			{
				logUtils.error("Excelsheet data is empty");
				ExtentReport.fail("Excelsheet data is empty");
				throw new customeException("Excelsheet data is empty");
			}
			String excelUserId = null;
			for(Object[] row:data)
			{
				excelUserId=row[0].toString();

				if(excelUserId.contains(userid) && excelUserId!=null)
				{
					row[0].toString();
					excelData.put("userid", row[0].toString());
					excelData.put("username", row[1].toString());
					excelData.put("password",row[2].toString());
					excelData.put("skills",row[3].toString());
					excelData.put("experience", row[4].toString());
					break;
				}
			}

			if(excelData.isEmpty())
			{
				logUtils.error("Excel data does not put in map");
				ExtentReport.fail("Excel data does not put in map");
				throw new customeException("Excel data does not put in map");
			}
			return excelData;

		} 
		catch (Exception e) 
		{
			logUtils.failure("Excelsheet unable to handle");
			ExtentReport.fail("Excelsheet unable to handle");
			throw new customeException("Excelsheet unable to handle");
		}
	}

	/**
	 * Update new Record 
	 * @param data
	 * @throws customeException
	 */
	private static boolean UpdateRecordInExcelsheet(Map<Object,Object> data) throws customeException
	{
		newUserId=genrateUserId();
		boolean flag=DataDriven.checkUserId(newUserId,excelpath,"LoginCredentials");
		
		while(flag==true)
		{
			newUserId=genrateUserId();
			flag=DataDriven.checkUserId(newUserId,excelpath,"LoginCredentials");
		}
		
		
		boolean updateFlag=DataDriven.writeDataToExcel(excelpath,"LoginCredentials",convertToString(data),newUserId);
		if(updateFlag==true)
		{
			System.out.println("User id is: "+newUserId);
			return true;
		}	
		return false;
	}
	
	/**
	 * Get user id 
	 * @return
	 */
	private static int genrateUserId()
	{
		return newUserId=newUserId+1;
	}
	
	/**
	 * Convert String to MAp
	 * @param data
	 * @return
	 * @throws customeException 
	 */
	private static Map<String,String> convertToString(Map<Object,Object> data) throws customeException
	{
		try
		{
			Map<String, String> stringMap = new HashMap<>();
			for (Map.Entry<Object, Object> entry : data.entrySet()) 
			{
				stringMap.put(entry.getKey().toString(), entry.getValue().toString());
			}
			return stringMap;
		} 
		catch (Exception e) 
		{
			throw new customeException("Does not convert String to Object");
		}
	}

}
