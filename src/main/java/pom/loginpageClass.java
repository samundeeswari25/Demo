package pom;

import Base.baseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.io.IOException;

public class loginpageClass extends baseClass {
    public By img = By.xpath("//img[@referrerpolicy='origin-when-cross-origin']");
    public By userName = By.xpath("//input[@autocomplete='username webauthn']");
    public By passWord = By.xpath("//input[@type='password']");
    public By login = By.xpath("//span[text()='Log in']");
    public By createBtn=By.xpath("//span[text()='Create new account']");

    public void homepageImage() throws IOException {
        WebElement ss = driver.findElement(img);
        ssusingwebelement(ss, "pic");
    }

    public void enterUsername() {
        WebElement name = driver.findElement(userName);
        name.sendKeys("Rahul");
    }

    public void usingPassword() {
        WebElement pwd = driver.findElement(passWord);
        pwd.sendKeys("@#$%&*");
    }

    public void usingLogin() {
        WebElement Login = driver.findElement(login);
        Login.click();

    }
    public void CreateBtn(){
        WebElement clickBtn = driver.findElement(createBtn);
        clickBtn.click();
    }
}
