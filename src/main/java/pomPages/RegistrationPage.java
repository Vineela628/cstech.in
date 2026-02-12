package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage {
	
	@FindBy(id="txtName")
	private WebElement nameTextField;
	
	@FindBy(id="txtEmail")
	private WebElement emailTextField;
	
	@FindBy(id="txtPassword")
	private WebElement passwordTextField;
	
	@FindBy(id="txt_mobile")
	private WebElement mobileTextField;
	
	@FindBy(xpath="//div[@class='recaptcha-checkbox-border']")
	private WebElement iAmNotRobotTextField;
	
	@FindBy(xpath="//label[@for='checkbox-signup']")
	private WebElement termsAndConditionTextField;
	
	@FindBy(id="btnSignUp")
	private WebElement signUpTextField;
	
	
	WebDriver driver;
	
	public RegistrationPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		this.driver=driver;
	}

	public WebElement getNameTextField() {
		return nameTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getMobileTextField() {
		return mobileTextField;
	}

	public WebElement getiAmNotRobotTextField() {
		return iAmNotRobotTextField;
	}

	public WebElement getTermsAndConditionTextField() {
		return termsAndConditionTextField;
	}

	public WebElement getSignUpTextField() {
		return signUpTextField;
	}
	
	
	public void registrationOperation(String name,String email,String password,String mobile) throws InterruptedException {
		getNameTextField().sendKeys(name);
		getEmailTextField().sendKeys(email);
		getPasswordTextField().sendKeys(password);
		getMobileTextField().sendKeys(mobile);
		driver.switchTo().frame(0);
		getiAmNotRobotTextField().click();
		driver.switchTo().defaultContent();
		Thread.sleep(40000);
		//getTermsAndConditionTextField().click();
		getSignUpTextField().click();
	}

	
	

}
