package com.selenium.demo;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class FirstTest extends BaseSeleniumTest {

    @Test
    public void testGoogleTitle() {
        performanceTracker.startStep("Navigate to Google");
        driver.get("https://www.google.com");
        captureScreenshot("Google Home Page");
        performanceTracker.endStep("Navigate to Google", PerformanceTracker.StepStatus.PASSED);

        System.out.println("Title: " + driver.getTitle());
    }

    @Test
    public void createIdOnAutomationExercise() {
        performanceTracker.startStep("Navigate to Automation Exercise");
        driver.get("https://automationexercise.com/");
        System.out.println("Title: " + driver.getTitle());
        captureScreenshot("Automation Exercise Home Page");
        performanceTracker.endStep("Navigate to Automation Exercise", PerformanceTracker.StepStatus.PASSED);

        // click on login / signup
        performanceTracker.startStep("Click Signup/Login");
        driver.findElement(By.xpath("//*[text()=' Signup / Login']")).click();
        captureScreenshot("Signup/Login Page");
        performanceTracker.endStep("Click Signup/Login", PerformanceTracker.StepStatus.PASSED);

        // signup with user
        performanceTracker.startStep("Fill Signup Form");
        driver.findElement(By.cssSelector("[data-qa='signup-name']")).sendKeys("Test");
        driver.findElement(By.cssSelector("[data-qa='signup-email']"))
                .sendKeys("Test_" + System.currentTimeMillis() + "@test.com");
        driver.findElement(By.cssSelector("[data-qa='signup-button']")).click();
        captureScreenshot("After Signup Submission");
        performanceTracker.endStep("Fill Signup Form", PerformanceTracker.StepStatus.PASSED);
    }
}