package org.example.day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GooglePage {
    WebDriver driver;
    @BeforeTest
    public void setUp(){
         driver=new ChromeDriver();
    }
    @Test
    public void validateTitle(){
        driver.get("https://www.google.com");
        driver.manage().window().maximize();
        String title= driver.getTitle();
        Assert.assertTrue(title.contains("oogle"));
//        driver.close();
        driver.quit();
    }
}
