package com.testingacademy.TTATestPkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TTATest {
    @Test
    public void testTTA() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://tta-bank-digital-973242068062.us-west1.run.app/");
        WebElement signUpBtn = driver.findElement(By.xpath("//button[text()='Sign Up']"));
        signUpBtn.click();
        Thread.sleep(5000);
        WebElement fullName = driver.findElement(By.xpath("//input[@type='text']"));
        fullName.sendKeys("John Doe");
        WebElement email = driver.findElement(By.xpath("//input[@type='email']"));
        email.sendKeys("john@gmail.com");
        WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
        password.sendKeys("12345678");
        WebElement createAccount = driver.findElement(By.xpath("//button[@type='submit']"));
        createAccount.click();
        Thread.sleep(5000);
        WebElement fundsBtn = driver.findElement(By.xpath("//button[text()='Transfer Funds']"));
        fundsBtn.click();
    }
}
