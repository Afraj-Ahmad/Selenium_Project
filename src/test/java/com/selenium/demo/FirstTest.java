package com.selenium.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstTest {

    WebDriver driver = new ChromeDriver();

    @Test
    public void testGoogleTitle() {
        // WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());
        driver.quit();
    }

    @Test
    public void createIdOnAutomationExercise() {
        driver.get("https://automationexercise.com/");
        System.out.println("Title: " + driver.getTitle());

        //click on login / signup
        driver.findElement(By.xpath("//*[text()=' Signup / Login']")).click();

        //signup with user
        driver.findElement(By.cssSelector("[data-qa='signup-name']")).sendKeys("Test");
        driver.findElement(By.cssSelector("[data-qa='signup-email']")).sendKeys("Test@test.com");
        driver.findElement(By.cssSelector("[data-qa='signup-button']")).click();

        //

    }
}