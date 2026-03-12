package com.selenium.demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import java.time.Duration;

public class BaseSeleniumTest {
    protected WebDriver driver;
    protected PerformanceTracker performanceTracker;
    private VideoRecorder videoRecorder;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        performanceTracker = new PerformanceTracker();
        videoRecorder = new VideoRecorder();

        try {
            videoRecorder.startRecording(this.getClass().getSimpleName());
        } catch (Exception e) {
            System.err.println("Failed to start video recording: " + e.getMessage());
        }
    }

    @AfterClass
    public void tearDown() {
        try {
            videoRecorder.stopRecording();
        } catch (Exception e) {
            System.err.println("Failed to stop video recording: " + e.getMessage());
        }
        if (driver != null) {
            driver.quit();
        }
    }

    public void captureScreenshot(String stepName) {
        ScreenshotManager.captureScreenshot(driver, stepName);
    }
}
