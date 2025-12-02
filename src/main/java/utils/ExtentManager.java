package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;

public class ExtentManager {

    private static ExtentReports extent;

    public synchronized static ExtentReports getExtentReports() {

        if (extent == null) {

            extent = new ExtentReports();

            // ------ HTML Spark Report ------
            String htmlPath = System.getProperty("user.dir") + "/" +
                    (ConfigReader.get("reportHtmlPath") == null
                            ? "reports/ExtentReport.html"
                            : ConfigReader.get("reportHtmlPath"));

            createFolder(htmlPath);

            ExtentSparkReporter spark = new ExtentSparkReporter(htmlPath);
            spark.config().setDocumentTitle("Automation Test Report");
            spark.config().setReportName("Regression Execution Results");
            spark.config().setTheme(Theme.DARK);

            extent.attachReporter(spark);

            // ------- System Info ---------
            extent.setSystemInfo("Tester", System.getProperty("user.name"));
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        }

        return extent;
    }

    private static void createFolder(String filePath) {
        File file = new File(filePath);
        file.getParentFile().mkdirs();
    }
}
