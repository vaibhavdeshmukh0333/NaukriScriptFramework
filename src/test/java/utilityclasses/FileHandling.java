package utilityclasses;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandling
{
	private static FileReader reader;
	private static FileWriter writer;
	private static BufferedReader br;
	private static BufferedWriter bw;
	private static File file;
	private static FileOutputStream fileoutputStream;
	private static FileInputStream fileInputStream;
	
	public static File readFileLocation(String fileLocation)
	{
		file=new File(fileLocation);
		return file;
	}
	
	
	public static BufferedReader readFile(String fileLocation)
	{
		file=new File(fileLocation);
		try
		{
			br=new BufferedReader(new FileReader(file));
			
		}
		catch (FileNotFoundException e) 
		{
			System.out.println("File Not Found.."+e.getMessage());
		}
		return br;
	}
	
	
	
	public static  void writeFile(String filePath) throws customeException
	{
		file=new File(filePath);
		try
		{
			FileWriter writer=new FileWriter(file);
			bw=new BufferedWriter(writer);
		}
		catch(Exception e)
		{
			throw new customeException("File Not found");
		}	
	}

	public static FileOutputStream FileOutputStream(String filePath) throws customeException
	{
		try
		{
			file=new File(filePath);
			fileoutputStream=new FileOutputStream(file);
			return fileoutputStream;

		}
		catch(FileNotFoundException e)
		{
			throw new customeException("FileNotFoundException: "+e.getMessage());
		}
		catch(IOException e)
		{
			throw new customeException("Io Exception occured: "+e.getMessage());
		}
		catch(Exception e)
		{
			throw new customeException("Unexpected Exceptions occured: "+e.getMessage());
		}
	}
	
	public static FileInputStream fileInputStreamReader(String filePath) throws customeException
	{
		try
		{
			file=new File(filePath);
			fileInputStream=new FileInputStream(file);
			return fileInputStream;

		}
		catch(FileNotFoundException e)
		{
			throw new customeException("FileNotFoundException: "+e.getMessage());
		}
		catch(IOException e)
		{
			throw new customeException("Io Exception occured: "+e.getMessage());
		}
		catch(Exception e)
		{
			throw new customeException("Unexpected Exceptions occured: "+e.getMessage());
		}
	}
}
