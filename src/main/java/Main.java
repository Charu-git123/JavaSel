import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.rahulshettyacademy.com/locatorspractice/");
        //System.out.println(driver.getTitle());
        //System.out.println(driver.getCurrentUrl());

        driver.findElement(By.id("inputUsername")).sendKeys("Charu");
        driver.findElement(By.name("inputPassword")).sendKeys("123456");
        driver.findElement(By.className("signInBtn")).click();
        System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
        driver.findElement(By.linkText("Forgot your password?")).click();
        //Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Charu");
        driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("charu@gmail.com");
        //driver.findElement(By.xpath("//input[@placeholder='Email'][2]")).clear();
        //driver.findElement(By.xpath("//input[@placeholder='Email'][2]")).sendKeys("charu90@gmail.com");
        driver.findElement(By.xpath("//form/input[3]")).sendKeys("1234567891");
        driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
        System.out.println(driver.findElement(By.cssSelector("form p")).getText());
        driver.findElement(By.className("go-to-login-btn")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("inputUsername")).sendKeys("rahul");
        driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
        driver.findElement(By.id("chkboxOne")).click();
        driver.findElement(By.xpath("//button[@class='submit signInBtn']")).click();






       // driver.close();
    }
}
