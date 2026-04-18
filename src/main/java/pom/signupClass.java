package pom;

import Base.baseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.security.Key;

public class signupClass extends baseClass {
    public By mbloremail = By.xpath("//input[@inputmode='text']");
    public By enterPassword = By.xpath("//input[@type='password']");
    public By month = By.xpath("//span[text()='Month']");
    public By mon = By.xpath("//div[text()='August']");
    public By DAY = By.xpath("//span[text()='Day']");
    public By num = By.xpath("//div[text()='25']");
    public By year = By.xpath("//span[text()='Year']");
    public By countofyear = By.xpath("//div[text()='2009']");
    public By Fullname = By.xpath("(//input[@type='text'])[2]");
    public By userName2 = By.xpath("//input[@aria-label='Username']");
    public By submit = By.xpath("//span[text()='Submit']");
    public By aRA =By.xpath("//span[text()='I already have an account']");

    public void mblorMail() throws AWTException {
        WebElement mbl = driver.findElement(mbloremail);
        mbl.sendKeys("2345678");
        WebElement pwd = driver.findElement(enterPassword);
        pwd.sendKeys("@samU2509");
        scrollby(0, 500);
        WebElement Mont = driver.findElement(month);
        Scrollusingforclick(driver, month);
        WebElement aug = driver.findElement(mon);
        Scrollusingforclick(driver, mon);
        WebElement day = driver.findElement(DAY);
        Scrollusingforclick(driver, DAY);
        WebElement day1 = driver.findElement(num);
        Scrollusingforclick(driver, num);
        WebElement YEAR = driver.findElement(year);
        Scrollusingforclick(driver, year);
        WebElement count = driver.findElement(countofyear);
        Scrollusingforclick(driver, countofyear);
        WebElement Name = driver.findElement(Fullname);
        Name.sendKeys("samurahul");
        WebElement usn = driver.findElement(userName2);
        usn.click();
    }
    public void sub() {
        WebElement subMit = driver.findElement(submit);
        subMit.click();
    }
    public void newAccount(){
        WebElement account  = driver.findElement(aRA);
        account.click();
    }
}

