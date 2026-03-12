# Enhanced Test Reporting with Allure Reports, Screenshots & Video

[paste the content here]

# Enhanced Test Reporting with Allure Reports, Screenshots & Video

## Overview

This document provides a complete reference for the enhanced reporting system integrated into the Selenium test project. The system includes:
- **Allure Reports**: Enterprise-grade HTML reports with timeline and trends
- **Step Performance Tracking**: Execution time and status for each test step
- **Automatic Screenshots**: Captured after each step/action
- **Video Recording**: Screen recording of entire test execution
- **Performance Metrics**: Duration tracking for performance analysis

---

## Quick Start

### 1. Run Tests with Reports
```bash
# Run tests (generates Allure results)
mvn clean test

# Generate Allure HTML report
mvn allure:report

# View report in browser (opens at localhost:4040)
mvn allure:serve
```
### 2. View Results
- **Allure Report**: Open target/site/allure-report/index.html
- **Screenshots**: Located in target/allure-results/ (embedded in report)
- **Videos**: Located in target/test-videos/ (linked in report)

## Project Structure
```bash
New Files Added
src/test/java/com/selenium/demo/
├── BaseSeleniumTest.java          # Base class for all tests
├── ScreenshotManager.java         # Screenshot capture utility
├── PerformanceTracker.java        # Step timing and status tracking
├── VideoRecorder.java             # Screen recording manager
└── FirstTest.java                 # Updated test class (extends BaseSeleniumTest)

src/test/resources/
└── allure.properties              # Allure configuration

doc/
└── ALLURE_REPORTING_SETUP.md     # This file
```

## Dependencies Added to pom.xml
### Allure Integration
```bash
<!-- Allure TestNG Integration -->
<dependency>
    <groupId>io.qameta.allure</groupId>
    <artifactId>allure-testng</artifactId>
    <version>2.22.1</version>
    <scope>test</scope>
</dependency>

<!-- Allure Maven Plugin -->
<plugin>
    <groupId>io.qameta.allure</groupId>
    <artifactId>allure-maven</artifactId>
    <version>2.11.3</version>
</plugin>
```
## Video Recording
```bash
<!-- Monte Media for screen recording -->
<dependency>
    <groupId>io.github.brunoklein99</groupId>
    <artifactId>monte-media</artifactId>
    <version>0.7.7</version>
    <scope>test</scope>
</dependency>

<!-- Commons IO for file utilities -->
<dependency>
    <groupId>commons-io</groupId>
    <artifactId>commons-io</artifactId>
    <version>2.14.0</version>
    <scope>test</scope>
</dependency>
```

## How Reporting Works
### 1. Test Execution Flow
```bash
Test Start
    ↓
VideoRecorder.startRecording()
    ↓
Test Method Executes
    │
    ├─ Step 1: Navigate to URL
    │   ├─ captureScreenshot("Navigation")
    │   └─ PerformanceTracker logs: ~500ms
    │
    ├─ Step 2: Enter Input
    │   ├─ captureScreenshot("Input filled")
    │   └─ PerformanceTracker logs: ~200ms
    │
    └─ Step 3: Verify Result
        ├─ captureScreenshot("Result verified")
        └─ PerformanceTracker logs: ~300ms
    ↓
VideoRecorder.stopRecording()
    ↓
Test End
```

### 2. Allure Report Structure
#### Each test shows:

- **Test Information**: Test name, duration, status
- **Steps**: Each step with:
    - Step name and description
    - Execution duration (start → end time)
    - Status indicator (PASSED/FAILED)
    - Attached screenshots
    - Execution order
- **Attachments**: Screenshots and video recording link
- **Timeline**: Visual timeline of step execution

## Core Components
### BaseSeleniumTest.java
### Purpose: Base class for all Selenium tests
### Features:
    WebDriver initialization (@BeforeClass)
    WebDriver cleanup (@AfterClass)
    Video recording management
    Screenshot capture methods
    Performance tracking integration

## Usage:
```bash
public class MyTest extends BaseSeleniumTest {
    @Test
    public void myTest() {
        driver.get("https://example.com");
        captureScreenshot("Home page");
        // ... test steps
    }
}
```

## ScreenshotManager.java
### Purpose: Captures screenshots and attaches to Allure report
#### Methods:
    captureScreenshot(String stepName) - Captures and attaches screenshot
    Stores as PNG in target/allure-results/

### Integration: Used by BaseSeleniumTest.captureScreenshot()

## PerformanceTracker.java
### Purpose: Tracks execution time and status of each step
#### Methods:
    1. startStep(String stepName) - Begins step timing
    2. endStep(String stepName, StepStatus status) - Ends timing and logs to Allure
    3. Calculates duration automatically
Example:
```bash
performanceTracker.startStep("Login");
driver.findElement(By.id("username")).sendKeys("user");
driver.findElement(By.id("password")).sendKeys("pass");
driver.findElement(By.id("login")).click();
performanceTracker.endStep("Login", StepStatus.PASSED);
// Report shows: "Login" step took 2500ms
```

## VideoRecorder.java
### Purpose: Manages screen recording of test execution
### Features:

    1. Starts recording before each test (@BeforeClass)
    2. Stops recording after each test (@AfterClass)
    3. Saves with test name and timestamp
    4. Graceful error handling if recording fails

#### Storage: target/test-videos/
#### Format: .mov (macOS) or .avi (Windows/Linux)

### testng.xml Configuration
#### Updated to include Allure listener:
```bash
<listeners>
    <listener class-name="io.qameta.allure.testng.AllureTestNg"/>
</listeners>
```
This ensures Allure annotations are processed during test execution.

## Making Changes to Tests
### Adding a New Test with Reporting
```bash
public class NewFeatureTest extends BaseSeleniumTest {
    
    @Test
    public void testUserRegistration() {
        // Step 1: Navigate
        driver.get("https://example.com/signup");
        captureScreenshot("Registration page loaded");
        
        // Step 2: Fill form
        driver.findElement(By.id("email")).sendKeys("test@example.com");
        driver.findElement(By.id("password")).sendKeys("SecurePass123");
        captureScreenshot("Form filled");
        
        // Step 3: Submit
        driver.findElement(By.id("submit")).click();
        Thread.sleep(2000); // Wait for response
        captureScreenshot("Registration submitted");
        
        // Step 4: Verify
        String successMessage = driver.findElement(By.className("success")).getText();
        Assert.assertEquals("Registration successful!", successMessage);
        captureScreenshot("Success verified");
    }
}
```
### Using @Step Annotation
```bash
@Test
public void testLogin() {
    navigateToLoginPage();
    enterCredentials("user@example.com", "password");
    submitForm();
    verifyDashboardLoaded();
}

@Step("Navigate to login page")
private void navigateToLoginPage() {
    driver.get("https://example.com/login");
    captureScreenshot("Login page");
}

@Step("Enter credentials")
private void enterCredentials(String email, String password) {
    driver.findElement(By.id("email")).sendKeys(email);
    driver.findElement(By.id("password")).sendKeys(password);
    captureScreenshot("Credentials entered");
}
```
## Viewing Reports
### Option 1: Web Server (Recommended)
```bash
mvn allure:serve
# Opens report automatically at http://localhost:4040
# Press Ctrl+C to stop
```
### Option 2: Static HTML
```bash
mvn allure:report
# Open: target/site/allure-report/index.html in browser
```
## Report Sections
1. Suites: Overview of all test suites and their status
2. Tests: Detailed view of each test with:
    - Execution time
    - Steps and their durations
    - Attached screenshots/videos
    - Pass/fail status
3. Timeline: Chronological view of test execution
4. Behaviors: Tests organized by feature/capability
5. Packages: Tests organized by package structure

## Performance Data in Reports
### What Gets Tracked
### Each step shows:
    Step Name: Action being performed
    Duration: Time taken for step (milliseconds)
    Status: PASSED, FAILED, or SKIPPED
    Screenshot: Visual evidence of step result
    Timestamp: When step executed

## Example Report Output
```bash
Test: testUserLogin
Total Duration: 15,234 ms

Steps:
1. Navigate to Google
   Duration: 3,245 ms
   Status: PASSED
   [Screenshot attached]

2. Search for "Selenium"
   Duration: 890 ms
   Status: PASSED
   [Screenshot attached]

3. Click first result
   Duration: 2,100 ms
   Status: PASSED
   [Screenshot attached]

4. Verify page title
   Duration: 500 ms
   Status: PASSED
   [Screenshot attached]
```

## Video Recording Details
### When Recording Happens
    Start: Before test execution (@BeforeClass)
    Stop: After test execution (@AfterClass)
    Storage: target/test-videos/TestClassName_timestamp.mov

### File Size Considerations
    Average recording: 50-100 MB per test
    Depends on test duration and screen resolution
    Consider compressing videos for CI/CD pipelines

### Accessing Videos
    Videos are linked in Allure report under "Video" attachment
    Can be downloaded separately from target/test-videos/

### Troubleshooting Video Recording
### If recording fails:
    Check system permissions (screen recording access)
    Verify disk space available
    Check Java/OS compatibility (Monte Media support)
    Review logs in console output

## Maven Commands Reference
```bash
# Run all tests (generates Allure results)
mvn clean test

# Run specific test
mvn clean test -Dtest=FirstTest

# Run tests without video recording (faster)
mvn clean test -DskipVideoRecording=true  # [Optional parameter, if implemented]

# Generate Allure report (after tests)
mvn allure:report

# Serve Allure report with live update (recommended)
mvn allure:serve

# Clean test results and videos
mvn clean
# Regenerates Allure report
mvn allure:report

# Full pipeline
mvn clean test allure:report
```

## Troubleshooting

### Issue: Screenshots not appearing in report
- **Cause**: Test failed before screenshot was called
- **Solution**: Add screenshots at key points, not just at end
- **Check**: Verify target/allure-results/ contains files
### Issue: Video recording not starting
- **Cause**: Screen recording permission denied (macOS/Linux)
- **Solution**:
    - macOS: System Preferences → Security & Privacy → Screen Recording → Add Java
    - Linux: Check if X11 display is available
- **Alternative**: Disable video recording and use screenshots only
### Issue: Allure report not generating
- **Cause**: allure-maven-plugin not configured
- **Solution**: Verify <plugin> block in pom.xml
- **Check**: Run mvn help:describe -Dplugin=io.qameta.allure:allure-maven
### Issue: WebDriver not opening browser
- **Cause**: ChromeDriver not found or incompatible version
- **Solution**:
    - Update Selenium version in pom.xml
    - Verify ChromeDriver version matches browser version
    - Add webdrivermanager dependency for automatic driver management
### Issue: Tests run slow with recording
- **Cause**: Screen recording overhead (~5-10%)
- **Solution**:
    - Run more frequently in CI, recording only on failures
    - Use parameters to enable/disable recording
    - Consider parallel test execution

## Best Practices
### 1. Naming Convention

```bash
// Use descriptive step names
captureScreenshot("Login form with email field populated");
// NOT
captureScreenshot("Step 1");
```
### 2. Screenshot Placement

```bash
// Good: Screenshot after action
driver.findElement(By.id("btn")).click();
Thread.sleep(500);
captureScreenshot("Button clicked - results displayed");

// Avoid: Screenshot before action
captureScreenshot("Before clicking");
driver.findElement(By.id("btn")).click();
```
### 3. Use Assertions

```bash
// Good: Meaningful assertions
Assert.assertEquals("Dashboard", driver.getTitle());
captureScreenshot("Dashboard title verified");

// Avoid: No assertions, just screenshots
driver.get("url");
captureScreenshot("Page loaded");  // No validation
```
### 4. Test Independence

```bash
// Each test must be independent
@BeforeClass  // Runs before EACH test method
public void setUp() {
    initializeWebDriver();
    startVideoRecording();
}

@AfterClass   // Runs after EACH test method
public void tearDown() {
    stopVideoRecording();
    driver.quit();
}
```
### 5. Meaningful Step Names

```bash
// Good: Specific and descriptive
@Step("Fill delivery address with: {address}")
private void fillAddress(String address) {
    // ...
}

// Avoid: Generic
@Step("Fill form")
private void fillForm() {
    // ...
}
```
## Integration with CI/CD
### Example: GitHub Actions

````bash
- name: Run Selenium Tests
  run: mvn clean test allure:report

- name: Upload Allure Report
  uses: actions/upload-artifact@v2
  if: always()
  with:
    name: allure-report
    path: target/site/allure-report

- name: Upload Test Videos
  uses: actions/upload-artifact@v2
  if: always()
  with:
    name: test-videos
    path: target/test-videos
````
## Example: Jenkins

```bash
stage('Test') {
    steps {
        sh 'mvn clean test allure:report'
    }
}
stage('Publish Reports') {
    steps {
        publishHTML([
            reportDir: 'target/site/allure-report',
            reportFiles: 'index.html',
            reportName: 'Allure Report'
        ])
    }
}
```
## Advanced Configuration
### allure.properties Examples
#### Located in: src/test/resources/allure.properties

```bash
# Report title
allure.report.title=Selenium Test Automation Report

# Video attachment settings
allure.video.attachment.enabled=true
allure.video.attachment.size=100mb

# Screenshot attachment settings
allure.screenshot.attachment.enabled=true
```

## Custom Report Directory
### In pom.xml:

```bash
<plugin>
    <groupId>io.qameta.allure</groupId>
    <artifactId>allure-maven</artifactId>
    <configuration>
        <reportVersion>2.22.1</reportVersion>
        <resultsDirectory>${project.build.directory}/allure-results</resultsDirectory>
        <reportDirectory>${project.build.directory}/allure-report</reportDirectory>
    </configuration>
</plugin>
```

## Maintenance & Cleanup
### Cleaning Old Reports
```bash
# Remove all generated reports and results
mvn clean

# Remove videos only
rm -rf target/test-videos/

# Remove Allure results only
rm -rf target/allure-results/
```

### Archiving Results
```bash
# Backup reports before next run
cp -r target/site/allure-report ~/allure-reports-backup-$(date +%s)
```

## Summary
### The enhanced reporting system provides:
- *✅* Comprehensive visibility into test execution via Allure Reports
- *✅* Performance metrics with step-by-step timing
- *✅* Visual evidence via screenshots after each step
- *✅* Complete recordings of test execution for debugging
- *✅* Enterprise-grade reporting with trends and history

### Use this documentation as a reference while implementing and maintaining the reporting infrastructure.

## For questions or issues, refer to:

- *Allure Reports Documentation*: https://docs.qameta.io/allure/
- *Selenium Documentation*: https://www.selenium.dev/documentation/
- *TestNG Documentation*: https://testng.org/