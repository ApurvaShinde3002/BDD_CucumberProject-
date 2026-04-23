package StepDefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Stepdef {
	
	WebDriver driver;
	
	@Given("user go to home page")
	public void user_go_to_home_page() {
	    // Write code here that turns the phrase above into concrete actions
	
		driver=new ChromeDriver();
		
	}

	@When("user open the website {string}")
	public void user_open_the_website(String url) {
	    // Write code here that turns the phrase above into concrete actions
	   driver.get(url);   
	}

	@When("user enter the uname {string} user enter the pass {string}")
	public void user_enter_the_uname_user_enter_the_pass(String username, String password) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	  Thread.sleep(3000);
	  driver.findElement(By.name("username")).sendKeys(username);
	  Thread.sleep(3000);
	  driver.findElement(By.name("password")).sendKeys(username);
	}
	

	@When("user click on login")
	public void user_click_on_login() {
	    // Write code here that turns the phrase above into concrete actions
	    driver.findElement(By.className("oxd-button")).click();
	    
	}

	@Then("user close the website")
	public void user_close_the_website() {
	    // Write code here that turns the phrase above into concrete actions
	   driver.close();
	}


}
