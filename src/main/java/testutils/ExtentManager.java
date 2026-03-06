package testutils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager
{
    public static ExtentReports extent;

    public static ExtentReports getExtentReport()
    {
        if(extent== null)
        {
            ExtentSparkReporter reporter= new ExtentSparkReporter("reports/TestReport.html");
            extent= new ExtentReports();
            extent.attachReporter(reporter);
        }
        return extent;
    }

}
