package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        /*driver.get("https://sauce-demo.myshopify.com/account/login");
        driver.manage().window().maximize();
//        driver.findElement(By.xpath("//span[text()='Menu']")).click();
        driver.findElement(By.xpath("//input[@id = 'customer_email']")).sendKeys("john01@gmail.com");b
        driver.findElement(By.xpath("//input[@type = 'password']")).sendKeys("Hsr@1234");
        driver.findElement(By.xpath("//a[text()='Forgot your password?']")).click();

         */
        Thread.sleep(1000);
        driver.get("https://sauce-demo.myshopify.com/account/register");
        Thread.sleep(1000);
//        System.out.println(driver.findElement(By.xpath("//label[text()='Username']")).getText());
//      driver.findElement(By)
//        WebElement element = driver.findElement(By.xpath("//h1[text()='Customer Login']"));
//      element.sendKeys("john01@gmail.com");
//        System.out.printf("Printing the Text: "+ element.getText());
        System.out.println(driver.findElement(By.xpath("//h1[contains(text(),'Create Account')]")).getText());
        //driver.findElement(By.xpath("[contains(@name,'customer[first_name]')]")).sendKeys("Firstname Demo");
        //driver.findElement(By.xpath("//input[@name='customer[last_name]' and @id='last_name']")).sendKeys("Demo surname");
        //driver.findElement(By.xpath("//input[@type='email' or @name='[email]']")).sendKeys("abc@gmail.com");
        //System.out.println(driver.findElement(By.xpath("//label[contains(text(),'Password')]/parent::div")).getText());
        //System.out.println(driver.findElement(By.xpath("//div[@id='password']/label[@class='login']")).getText());
    }
}
