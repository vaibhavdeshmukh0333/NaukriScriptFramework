package utilityclasses;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class ExtentReport {

    private static ExtentReports extent;
    private static ExtentSparkReporter spark;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static String OUTPUT_FOLDER="src\\test\\resources\\report";
    
    public static ExtentReports getInstance()
    {
		if (extent == null) {
			initializeExtentReport();
		}
		return extent;
	}

    public static void initializeExtentReport() {
        if (extent == null) 
        {
        	File reportDir = new File(OUTPUT_FOLDER);
        	if (!reportDir.exists()) {
        	    reportDir.mkdirs(); // ✅ Ensure folder exists
        	}
           // String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            //String reportPath = "src/test/resources/report/ExtentReport_" + timeStamp + ".html";
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            String reportPath = OUTPUT_FOLDER + File.separator + "Naukri_Report_" + timestamp + ".html";


            spark = new ExtentSparkReporter(reportPath);
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setDocumentTitle("Naukri Apply Report");
            spark.config().setReportName("Naukri Apply Job's Report");
            spark.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");
            spark.config().setCss(".brand-logo { background: url('logo.png') no-repeat; background-size: contain; }");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("Project", "Naukri Apply Job's");
        }
    }

    public static void createTest(String testName) {
        ExtentTest extentTest = extent.createTest(testName);
        test.set(extentTest);
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }

    public static void pass(String message) {
        getTest().log(Status.PASS, message);
    }

    public static void fail(String message)
    {
        getTest().log(Status.FAIL, message);
    }

    public static void info(String message) {
        getTest().log(Status.INFO, message);
    }

    public static void skip(String message) {
        getTest().log(Status.SKIP, message);
    }

    public static void warning(String message) {
        getTest().log(Status.WARNING, message);
    }
  
    
    public static void success(String message,String path) 
    {
        try
        {
        	
           
                getTest().pass(message,
                    MediaEntityBuilder.createScreenCaptureFromBase64String(path).build());
            
        }
        
        catch (Exception e)
        {
			e.printStackTrace();
		}
        
    }
    

	public static void setTest(ExtentTest extentTest) {
		test.set(extentTest);
	}

	public static void removeTest() {
		test.remove();
	}
	

}
