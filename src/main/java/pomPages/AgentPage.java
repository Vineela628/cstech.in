package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AgentPage {
	@FindBy(id="ContentPlaceHolder1_txt_name")
	private WebElement nameTextField;
	
	@FindBy(id="ContentPlaceHolder1_txt_mobile")
	private WebElement mobileTextField;
	
	@FindBy(id="ContentPlaceHolder1_txt_email")
	private WebElement emailTextField;
	
	@FindBy(id="ContentPlaceHolder1_txt_pass")
	private WebElement passTextField;
	
	@FindBy(id="ContentPlaceHolder1_ddl_lead")
	private WebElement selectTextField;
	
	@FindBy(id="ContentPlaceHolder1_btn_submit")
	private WebElement submitTextField;
//	WebDriver driver;
	public AgentPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
//		this.driver=driver;	
	}
	public WebElement getNameTextField() {
		return nameTextField;
	}
	public WebElement getMobileTextField() {
		return mobileTextField;
	}
	public WebElement getEmailTextField() {
		return emailTextField;
	}
	public WebElement getPassTextField() {
		return passTextField;
	}
	public WebElement getSelectTextField() {
		return selectTextField;
	}
	public WebElement getSubmitTextField() {
		return submitTextField;
	}	
	public void agentOperation(String name,String mobile,String email,String password) throws InterruptedException {
		getNameTextField().sendKeys(name);
		getMobileTextField().sendKeys(mobile);
		getEmailTextField().sendKeys(email);
		getPassTextField().sendKeys(password);
		getSubmitTextField().click();
		getEmailTextField().click();
		getSubmitTextField().click();
	}
		
}
