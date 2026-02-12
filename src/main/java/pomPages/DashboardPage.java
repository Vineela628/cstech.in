package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {

	@FindBy(xpath = "//span[text()='Team']")
	private WebElement teamMenu;

	@FindBy(xpath = "//span[text()='Agents']")
	private WebElement agentsOption;

	@FindBy(xpath = "//span[text()='Call List ']")
	private WebElement callListOption;

	@FindBy(xpath = "//span[text()='Add - Power Import']")
	private WebElement powerOption;



	WebDriver driver;

	public DashboardPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}

	public WebElement getTeamMenu() {
		return teamMenu;
	}

	public WebElement getAgentsOption() {
		return agentsOption;
	}

	public WebElement getCallListOption() {
		return callListOption;
	}

	public WebElement getPowerOption() {
		return powerOption;
	}

	public void selectAgentsFromTeam() {
		Actions act = new Actions(driver);
		act.moveToElement(getTeamMenu()).perform();
		getAgentsOption().click();
	}

	public void selectCallList() {
		Actions act = new Actions(driver);
		act.moveToElement(getCallListOption()).perform();
		getPowerOption().click();
	}

}

