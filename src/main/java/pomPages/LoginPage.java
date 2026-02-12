package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(id="txtEmailId")
	private WebElement emailTextField;
	
	@FindBy(id="txtPassword")
	private WebElement passwordTextField;
	
	@FindBy(xpath="//input[@type='submit']")
	private WebElement loginTextField;
	
	
//	WebDriver driver;
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
//		this.driver=driver;
	}
	public WebElement getEmailTextField() {
		return emailTextField;
	}
	public WebElement getPasswordTextField() {
		return passwordTextField;
	}
//	public WebDriver getDriver() {
//		return driver;
//	}
	public WebElement getLoginTextField() {
		return loginTextField;
	}
	
	public void loginOperation(String email,String password) throws InterruptedException {
		getEmailTextField().sendKeys(email);
		getPasswordTextField().sendKeys(password);
		getLoginTextField().click();
	}
	
	
}
