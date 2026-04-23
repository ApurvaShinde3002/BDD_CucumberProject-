package StepDefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BackgroungdfOrangeHRM {
	
	WebDriver driver;

	@Given("open the dashboard of login page")
	public void open_the_dashboard_of_login_page() {
	    // Write code here that turns the phrase above into concrete actions
	    driver=new ChromeDriver();
	}

	@When("open the dashboard login page of orange hrm website")
	public void open_the_dashboard_login_page_of_orange_hrm_website() {
	    // Write code here that turns the phrase above into concrete actions
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

	@When("click on username and password")
	public void click_on_username_and_password() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	    Thread.sleep(3000);
	    driver.findElement(By.name("username")).sendKeys("Admin");
	    Thread.sleep(3000);
	    driver.findElement(By.name("password")).sendKeys("admin123");
	}

	@When("click on submit button of orange hrm")
	public void click_on_submit_button_of_orange_hrm() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	   driver.findElement(By.className("oxd-button")).click();
	   Thread.sleep(3000);
	}

	@Then("verify the page is navigate on next page")
	public void verify_the_page_is_navigate_on_next_page() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	    Thread.sleep(5000);
	    System.out.println("Login successfully");
	}

	@When("to click on PIM functionality")
	public void to_click_on_pim_functionality() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("(//span[@class=\"oxd-text oxd-text--span oxd-main-menu-item--name\"])[2]")).click();
	}

	@When("to click on PIM ADD button")
	public void to_click_on_pim_add_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		Thread.sleep(3000);
	    driver.findElement(By.xpath("//button[@class=\"oxd-button oxd-button--medium oxd-button--secondary\"]")).click();	
	    }

	@Then("to filled the all fields of form")
	public void to_filled_the_all_fields_of_form() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		Thread.sleep(5000);
		driver.findElement(By.name("firstName")).sendKeys("Neha");
	    Thread.sleep(3000);
	    driver.findElement(By.name("middleName")).sendKeys("Rahul");
	    Thread.sleep(3000);
	    driver.findElement(By.name("lastName")).sendKeys("More");
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//button[@class=\"oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space\"]")).click();
	}
	

     @When("to click on Time functionality")
     public void to_click_on_time_functionality() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
     Thread.sleep(5000);
     driver.findElement(By.xpath("//div[@class=\"oxd-autocomplete-text-input oxd-autocomplete-text-input--active\"]")).sendKeys("Neha Rahul More");
     Thread.sleep(3000);
     driver.findElement(By.xpath("//button[@class=\"oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space\"]")).click();
    }

    @When("Enter employee name")
    public void enter_employee_name() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
   }

   @Then("click on view button")
   public void click_on_view_button() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
   }



//
//	@When("to click on Admin functionality")
//	public void to_click_on_admin_functionality() throws InterruptedException {
//		Thread.sleep(3000);
//	    // Write code here that turns the phrase above into concrete actions
//	    driver.findElement(By.xpath("(//span[@class=\"oxd-text oxd-text--span oxd-main-menu-item--name\"])[1]")).click();
//	}
//
//	@When("to click on Admin Add button")
//	public void to_click_on_admin_add_button() throws InterruptedException {
//	    // Write code here that turns the phrase above into concrete actions
//		Thread.sleep(3000);
//	    driver.findElement(By.xpath("//button[@class=\"oxd-button oxd-button--medium oxd-button--secondary\"]")).click();
//	    
//	}
//
//	@Then("to add the new Admin User using fill all options")
//	public void to_add_the_new_admin_user_using_fill_all_options() throws InterruptedException {
//		Thread.sleep(6000);
//		// Write code here that turns the phrase above into concrete actions
//		Select select = new Select(driver.findElement(By.xpath("(//div[@class=\"oxd-select-text-input\"])[1]")));
//	    select.selectByVisibleText("Admin");
//	    Thread.sleep(3000);
//	    
//	    Select select1 = new Select(driver.findElement(By.xpath("(//div[@class=\"oxd-select-text-input\"])[2]")));
//	    select1.selectByVisibleText("Enabled");
//	    Thread.sleep(3000);
//		
//		
//		driver.findElement(By.xpath("//div[@class=\"oxd-autocomplete-text-input oxd-autocomplete-text-input--active\"]")).sendKeys("Neha");
//	    Thread.sleep(3000);
//	    driver.findElement(By.xpath("//input[@class=\"oxd-input oxd-input--active\"]")).sendKeys("Nehaa");
//	    Thread.sleep(3000);
//	    driver.findElement(By.xpath("(//input[@class=\"oxd-input oxd-input--active\"])[2]")).sendKeys("Neha123");
//	    Thread.sleep(3000);
//	    driver.findElement(By.xpath("(//input[@class=\"oxd-input oxd-input--active\"])[4]")).sendKeys("Neha123");
//	    Thread.sleep(3000);
//	    driver.findElement(By.xpath("(//button[@class=\"oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space\"])")).click();
//	
//	}
//	
}
