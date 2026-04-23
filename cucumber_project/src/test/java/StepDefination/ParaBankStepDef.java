package StepDefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ParaBankStepDef {
//@Before
	//@Before("@Smoke")
	//@Before(Order=1)
	WebDriver driver;
	
	@Before(value="@Smoke or @UnitTest",order=1)
public void openChrome()
{
	driver=new ChromeDriver();
	System.out.println("browser open");
}
	@Before(order=2)
	public void openChrome2()
	{
		System.out.println("browser open 2");
	}
	
	@After(order=1)
	public void closeChrome() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.close();
		System.out.println("Browser close");
	}
	
	@After(order=2)
	public void closeChrome2()
	{
		
		System.out.println("Browser close2");
	}
	
	@BeforeStep
	public void Beforestep()
	{
		System.out.println("enter inside step");
	}
	
	@AfterStep
	public void Afterstep()
	{
		System.out.println("After step");
	}
	
@Given("para bank website browser is open")
public void para_bank_website_browser_is_open() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
    Thread.sleep(3000);
	driver.get("https://parabank.parasoft.com/");
    
}

@When("user enter username and password for parabank website")
public void user_enter_username_and_password_for_parabank_website() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
	Thread.sleep(3000);
    driver.findElement(By.name("username")).sendKeys("admin");
    Thread.sleep(3000);
    driver.findElement(By.name("password")).sendKeys("gsgf");
    
}

@When("user click on login button")
public void user_click_on_login_button() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
	Thread.sleep(3000);
    driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
    Thread.sleep(3000);
}

@Then("user switch to home page")
public void user_switch_to_home_page() {
	System.out.println("Login Sucessfully");
    
}

@When("user click on submit button")
public void user_click_on_submit_button() {
	System.out.println("submitted");
}
}
