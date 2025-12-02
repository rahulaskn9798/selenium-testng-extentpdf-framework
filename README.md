# Selenium + TestNG Framework (Chrome) with Extent PDF Report

## Features
- Java + Selenium 4
- TestNG runner
- WebDriverManager for driver binaries (Chrome only)
- ExtentReports with PDF reporter
- Screenshot on failure
- Thread-safe driver and reports (basic ThreadLocal)
- Maven-based (import into Eclipse as existing Maven project)

## How to run
1. Import project into Eclipse (File → Import → Maven → Existing Maven Projects).
2. Update `src/test/resources/config.properties` (URL, browser if needed).
3. Run tests from Eclipse (right click `testng.xml` → Run As → TestNG Suite) or via CLI:
```
mvn test
```

## Notes
- The `extentreports-pdf` dependency is included — depending on ExtentReports versions you might need to adjust the version.
- Reports will be generated at the path set in `config.properties` (default `reports/extent-report.pdf`).
