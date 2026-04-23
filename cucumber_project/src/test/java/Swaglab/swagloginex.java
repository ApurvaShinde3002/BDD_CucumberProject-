package Swaglab;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Pomobj.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class swagloginex {
	
	WebDriver driver;
    LoginPage obj;

@Given("user redirect to the homepage")
public void user_redirect_to_the_homepage() {
    // Write code here that turns the phrase above into concrete actions
     driver = new ChromeDriver();
     obj=new LoginPage(driver);
}

@When("user open the swaglab website {string}")
public void user_open_the_swaglab_website(String url) {
    // Write code here that turns the phrase above into concrete actions
    driver.get(url);
}

@When("user enter the Ename {string} user the password {string}")
public void user_enter_the_ename_user_the_password(String Ename, String password) throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
    Thread.sleep(3000);
    obj.EnterUserName(Ename);
    //driver.findElement(By.id("user-name")).sendKeys(Ename);
    Thread.sleep(3000);
    obj.EnterPassword(password);
   // driver.findElement(By.id("password")).sendKeys(password);
}

@When("user click on loginbutton")
public void user_click_on_loginbutton() throws InterruptedException {
	 Thread.sleep(3000);
	obj.loginbtn();
    // Write code here that turns the phrase above into concrete actions
  //  driver.findElement(By.id("login-button")).click();
}

@Then("user close the swaglab website")
public void user_close_the_swaglab_website() {
    // Write code here that turns the phrase above into concrete actions
    driver.close();
}




}
