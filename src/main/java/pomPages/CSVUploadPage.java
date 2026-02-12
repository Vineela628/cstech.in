package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CSVUploadPage {
	
	@FindBy(id="ContentPlaceHolder1_txtlistname")
	private WebElement nameTextFeild;
	
	@FindBy(xpath="//button[@type='button']")
	private WebElement selectTextFeild;
	
	@FindBy(xpath="//label[text()=' Select All']")
	private WebElement selectallTextFeild;
	

	@FindBy(xpath="//input[@type='file']")
	private WebElement fileTextFeild;
	
	@FindBy(id="[id='btnUp']")
	private WebElement uploadTextFeild;
	
WebDriver driver;
	
	public void csvUploadPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		this.driver=driver;
	}

	public WebElement getNameTextFeild() {
		return nameTextFeild;
	}

	public WebElement getSelectTextFeild() {
		return selectTextFeild;
	}

	public WebElement getSelectallTextFeild() {
		return selectallTextFeild;
	}

	public WebElement getFileTextFeild() {
		return fileTextFeild;
	}

	public WebElement getUploadTextFeild() {
		return uploadTextFeild;
	}

	public WebDriver getDriver() {
		return driver;
	}
	public void csvuploadOperation(String name,String mobile,String email,String password) throws InterruptedException {
		getNameTextFeild().sendKeys(name);
		getSelectTextFeild().click();
		getSelectallTextFeild().click();
		getFileTextFeild().click();
		getFileTextFeild().sendKeys(".\\src\\test\\resources\\TestData\\Sample File.xlsx");
		getUploadTextFeild().click();
		
		
	}

}
