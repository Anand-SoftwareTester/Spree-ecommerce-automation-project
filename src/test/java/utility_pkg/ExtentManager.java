package utility_pkg;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
	

	    private static ExtentReports extent;

	    public static ExtentReports getInstance() {

	        if (extent == null) {
	            ExtentSparkReporter reporter =
	                new ExtentSparkReporter("C:\\Users\\anand\\OneDrive\\Desktop\\Automation_project\\automation_report.html");

	            reporter.config().setDocumentTitle("Automation Test Report");
	            reporter.config().setReportName("Functional Testing");
	            reporter.config().setTheme(Theme.DARK);

	            extent = new ExtentReports();
	            extent.attachReporter(reporter);

	            extent.setSystemInfo("OS", "Windows 11");
	            extent.setSystemInfo("Tester", "Anand");
	            extent.setSystemInfo("Browser", "Chrome");
	        }

	        return extent;
	    }
	}



