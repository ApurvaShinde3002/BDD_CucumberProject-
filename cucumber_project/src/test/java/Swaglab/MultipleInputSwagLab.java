package Swaglab;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MultipleInputSwagLab {

	WebDriver driver;

    @Given("Open the Chrome Browser for swag lab")
    public void open_the_chrome_browser_for_swag_lab() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @When("To set data for (.*) and (.*)$")
    public void to_set_data_for_abc_and_gshgfsa(String username, String Pass) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(Pass);
    }

//    @When("Click on Login button of swag lab website")
//    public void click_on_login_button_of_swag_lab_website() {
//        driver.findElement(By.id("login-button")).click();
//    }
    

   @When("Click on login button of swag lab website")
   public void click_on_login_button_of_swag_lab_website() {
    // Write code here that turns the phrase above into concrete actions
      driver.findElement(By.id("login-button")).click();
   }


    @Then("verify login is successfully")
    public void verify_login_is_successfully() {
        System.out.println("Login is successfully");
    }
//    @When("To set data for xyz and fdg")
//    public void to_set_data_for_xyz_and_fdg() {
//        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
//    }
	
}
