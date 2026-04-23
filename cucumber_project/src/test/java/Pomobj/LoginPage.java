package Pomobj;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	public  LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
	}
	
	@FindBy(id="user-name")
	WebElement username;
	
	@FindBy(id="password")
	WebElement Password;
	
	@FindBy(id="login-button")
	WebElement submit;
	
	public void EnterUserName(String uname) {
		username.sendKeys(uname);
	}
	public void EnterPassword(String pass) {
		
		Password.sendKeys(pass);
		
	}
	
	public void loginbtn() {
		
		submit.click();
	}

	
}
