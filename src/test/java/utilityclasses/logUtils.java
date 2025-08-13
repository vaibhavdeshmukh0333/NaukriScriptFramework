package utilityclasses;

import org.apache.log4j.Logger;

public class logUtils
{
	static Logger logger=Logger.getLogger(logUtils.class.getName());
	
	
	public static void startTest(String msg)
	{
		logger.info("===="+msg+" start====");
	}
	public static void info(String msg)
	{
		logger.info(msg);
	}
	
	public static void error(String error)
	{
		logger.error(error);
	}
	
	public static void endTest(String msg)
	{
		logger.info("===="+msg+" End====");
	}
	
	public static void success(String msg) {
        logger.info("SUCCESS: " + msg);
    }

    public static void warning(String msg) {
        logger.warn("WARNING: " + msg);
    }
    
    public static void failure(String msg) 
    {
        logger.info("FAILURE: " + msg);
    }
}
