package resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	public static ExtentReports getReportObject()
	{
	String path = System.getProperty("user.dir") + "\\reports\\index.html";		//path for reports
	ExtentSparkReporter reporter = new ExtentSparkReporter(path);				//syntax
	reporter.config().setReportName("Web automation results");					// used for reports page title name setting
	reporter.config().setDocumentTitle("Test results");
	
	ExtentReports extent = new ExtentReports();
	extent.attachReporter(reporter);
	extent.setSystemInfo("Tester", "Abu");
	return extent;
}

}
