package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsPractice {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo-qa-app.azurewebsites.net/text-box");
       // driver.manage().window().maximize();
        Thread.sleep(1000);
        //finding elements using CSS Selector
        driver.findElement(By.cssSelector("#userName")).sendKeys("Hello World");
        System.out.println(driver.findElement(By.cssSelector(".text-center")).getText());
        driver.findElement(By.cssSelector("[placeholder='name@example.com\']")).sendKeys("abc@gmail.com");
        driver.findElement(By.cssSelector("textarea[placeholder='Current Address']")).sendKeys("practicing locators");
        Thread.sleep(1000);
        System.out.println(driver.findElement(By.cssSelector("label[id^='userN']")).getText());
        System.out.println(driver.findElement(By.cssSelector("label[id$='ail-label']")).getText());
        System.out.println(driver.findElement(By.cssSelector("li[class*=' btn-light active']")).getText());
        Thread.sleep(1000);
        //finding elements by xpath
        driver.findElement(By.xpath("//textarea[@id='permanentAddress']")).sendKeys("finding elements");
        //driver.findElement(By.xpath("//button[text()='Submit']")).click();
        System.out.println(driver.findElement(By.xpath("//h1[text()='Text Box']")).getText());
    }
}
