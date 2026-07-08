package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathLocatorPractice {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        Thread.sleep(1000);
        driver.get("https://sauce-demo.myshopify.com/account/register");
        driver.manage().window().maximize();
        System.out.println(driver.findElement(By.xpath("//h1[contains(text(),'Create Account')]")).getText());
        driver.findElement(By.xpath("//input[contains(@name,'customer[first_name]')]")).sendKeys("Firstname Demo");
        driver.findElement(By.xpath("//input[@name='customer[last_name]' and @id='last_name']")).sendKeys("Demo surname");
        driver.findElement(By.xpath("//input[@type='email' or @name='[email]']")).sendKeys("abc");
        System.out.println(driver.findElement(By.xpath("//label[contains(text(),'Password')]/parent::div")).getText());
        System.out.println(driver.findElement(By.xpath("//div[@id='password']/label[@class='login']")).getText());
        System.out.println(driver.findElement(By.xpath("//input[contains(@name,'customer[password]')]/ancestor::div[1]")).getText());
        System.out.println(driver.findElement(By.xpath("//div[contains(@id,'create-account')]/descendant::div[2]")).getText());
    }
}
