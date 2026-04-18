package pom;

import Base.baseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class password  {

public  WebDriver driver;
    public password(WebDriver dr){
        this.driver = dr;
        PageFactory.initElements(dr,this);
    }

    @FindBy(xpath ="//input[@dir='ltr']")
    public WebElement mobNo;

    @FindBy(xpath = "//span[text()='Continue']")
    public WebElement ContinueBtn;

    public void mobiNo(){
        mobNo.sendKeys("8220107903");
    }
    public void conBtn(){
        ContinueBtn.click();
    }
}
