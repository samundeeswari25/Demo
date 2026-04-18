package stepDef;

import Base.baseClass;
import io.cucumber.java.en.*;
import pom.loginpageClass;

import pom.password;
import pom.signupClass;

import java.awt.*;
import java.io.IOException;

public class stepdefClass extends baseClass {
    loginpageClass loginpage = new loginpageClass();
    signupClass signup = new signupClass();
    password p = new password(driver);


    @Given("open the browser")
    public void open_the_browser() {
        openTheBrowser();
        maximize();
        implWait();

    }

    @Then("enter the url")
    public void enter_the_url() throws IOException {
        url("https://www.instagram.com");
        loginpage.homepageImage();
    }


    @When("enter the username")
    public void enter_the_username() {
        loginpage.enterUsername();
    }

    @When("enter the password")
    public void enter_the_password() {
        loginpage.usingPassword();
    }

    @Then("click the login btn")
    public void click_the_login_btn() {
        loginpage.usingLogin();

    }

    @Then("create a new btn")
    public void create_a_new_btn() {
        loginpage.CreateBtn();
    }


    @And("give all the details")
    public void give_all_the_details() throws InterruptedException, AWTException {
        signup.mblorMail();

    }

    @And("submit")
    public void submit() throws InterruptedException {
        signup.sub();
//        quit();
    }

    @Then("click reset btn")
    public void click_reset_btn() {
        signup.newAccount();
    }

    @Then("enter the mobileno")
    public void enter_the_mobileno() {
        p.mobiNo();
    }

    @Then("click continuebtn")
    public void click_continuebtn() {
        p.conBtn();
    }

}
