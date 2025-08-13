package utilityclasses;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * 
 */
public class DataDriven
{
	
	/**
	 * create static variable for reuse
	 */
    private static Workbook workbook;
    private static Sheet sheet;
    private static Row row;
    private static Cell cell;
    private static int last_row;
    private static int last_cell;
    private static FileInputStream fis;
    private static File file;
    private static FileOutputStream fos;

    
    
    /**
     * Read File based on file Path then find Sheet and return it.
     * @param filePath
     * @param sheetName
     * @return
     * @throws customeException
     */
    private static Sheet readExcelSheet(String filePath, String sheetName) throws customeException 
    {
        try 
        {
            file = new File(filePath);
            fis = new FileInputStream(file);
            workbook = new XSSFWorkbook(fis);
            
            return workbook.getSheet(sheetName); //return sheet
        } 
        catch (FileNotFoundException e) 
        {
            throw new customeException("Excel sheet path is not found: " + e.getMessage());
        } 
        catch (Exception e) 
        {
            throw new customeException("Unexpected error occurred: " + e.getMessage());
        }
        finally 
        {	
        	if(workbook!=null)//close workbook while it opened
        	{
        		try 
        		{
        			workbook.close();
				}
        		catch (Exception e2) 
        		{
					throw new customeException("Io Excetion: " +e2.getMessage());
				}
        	}
        	if(fis!=null)	//closed read file while it is opened
        	{
        		try 
        		{
        			fis.close();
				}
        		catch (Exception e2) 
        		{
					throw new customeException("Io Excetion: " +e2.getMessage());
				}
        	}
		}
    }

    /**
     * 
     * @param excelSheetPath
     * @param sheetName
     * @return
     * @throws customeException
     */
    public static Object[][] readData(String excelSheetPath, String sheetName) throws customeException 
    {
        try 
        {
            sheet = readExcelSheet(excelSheetPath, sheetName);

            if (sheet == null) 
            {
                logUtils.error("Sheet is null.");
                ExtentReport.fail("Sheet is null");
                throw new customeException("Sheet is null: " + sheetName);
            }

            last_row = sheet.getLastRowNum(); // total rows excluding header
            last_cell = sheet.getRow(0).getLastCellNum(); // number of columns

            Object[][] data = new Object[last_row][last_cell]; // exclude header

            for (int i = 1; i <= last_row; i++) 	//Traverse Row
            {
                row = sheet.getRow(i);	//getRow 
                if (row == null) continue;	//check row is null if it is null then move to next line

                for (int j = 0; j < last_cell; j++)//traverse cell
                {
                    cell = row.getCell(j);	//get cell
                    data[i - 1][j] = getCellAsString(cell); 
                }
            }

            return data;
        }
        catch (Exception e)
        {
            logUtils.error("Failed to read data: " + e.getMessage());
            ExtentReport.fail("Exception during Excel read: " + e.getMessage());
            throw new customeException("Exception while reading Excel data: " + e.getMessage());
        }
    }

    //Helper to handle all cell types as string
    private static String getCellAsString(Cell cell) 
    {
        if (cell == null) 
        	return "";

        switch (cell.getCellType()) //verify cell type
        {
            case STRING:
                return cell.getStringCellValue().trim();

            case NUMERIC:
                	//cell value is Date Format then using DateUtil class of Apache Poi check it
            		if(DateUtil.isCellDateFormatted(cell))
            		{
            			return String.valueOf(cell.getDateCellValue());
            		}	
            		else 
            		{
            			double d=cell.getNumericCellValue(); //cell numeric value is decimal then convert.
            			return (d==(long) d)? String.valueOf((long) d)  : String.valueOf(d); //check value if it is decimal then convert
					}

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());

            case FORMULA:
                try
                {
                    return cell.getStringCellValue();
                } 
                catch (IllegalStateException e) 
                {
                    return String.valueOf(cell.getNumericCellValue());
                }
            				
            default:
                return "";		//if no value then empty String return
        }
    }

    /**
     * Verify User id Exists 
     * @param userId
     * @param excelSheetPath
     * @param sheetName
     * @return
     */
    public static boolean checkUserId(int userId, String excelSheetPath, String sheetName) 
    {
        try
        {
            sheet = readExcelSheet(excelSheetPath, sheetName);
            if (sheet == null)
            	return false;

            int rowCount = sheet.getLastRowNum();

            for (int i = 1; i <= rowCount; i++) 
            {
                row = sheet.getRow(i);
                if (row == null) 
                	continue;

                cell = row.getCell(0);
               if ((cell.getCellType() == CellType.NUMERIC && (int) cell.getNumericCellValue() == userId) ||
                 (cell.getCellType() == CellType.STRING && cell.getStringCellValue().equals(String.valueOf(userId))))
                {
                	return true;
                }
            }
        } catch (Exception e) {
            logUtils.error("Error in checkUserId: " + e.getMessage());
            return false;
        }
        return false;
    }
    
    /**
     * write data in Excel Sheet
     * @param excelPath
     * @param sheetName
     * @param data
     * @param userId
     * @return
     * @throws customeException
     */
    public static boolean writeDataToExcel(String excelPath, String sheetName, Map<String, String> data, int userId) throws customeException 
    {
    	File file = new File(excelPath);
        Workbook workbook;
        Sheet sheet;

        if (!file.exists()) 
        {
            throw new customeException("Excel file does not exist at: " + file.getAbsolutePath());
        }

        if (!file.canWrite())
        {
            throw new customeException("Excel file is not writable.");
        }

        // 1. READ + Update workbook in memory
        try (FileInputStream fis = new FileInputStream(file)) 
        {
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
            if (sheet == null)
            {
                sheet = workbook.createSheet(sheetName);
            }

            int lastRow = sheet.getLastRowNum() + 1;
            Row row = sheet.createRow(lastRow);

            row.createCell(0).setCellValue(userId);
            row.createCell(1).setCellValue(data.getOrDefault("username", ""));
            row.createCell(2).setCellValue(data.getOrDefault("password", ""));
            row.createCell(3).setCellValue(data.getOrDefault("skills", ""));
            row.createCell(4).setCellValue(data.getOrDefault("experience", ""));
        } 
        catch (IOException e)
        {
            throw new customeException("Error while reading Excel: " + e.getMessage());
        }

        // 2. WRITE to file after closing input stream
        try (FileOutputStream fos = new FileOutputStream(file))
        {
            workbook.write(fos);
            workbook.close(); 
            return true;
        }
        catch (IOException e)
        {
        	e.printStackTrace();
            throw new customeException("Error while writing to Excel: " + e.getMessage());
        }
    }    
}
