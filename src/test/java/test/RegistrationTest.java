package test;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenricUtility.BaseClass;
import GenricUtility.ExcelUtility;
import GenricUtility.JavaUtility;
import GenricUtility.PropertiesUtility;
import pomPages.AgentPage;
import pomPages.DashboardPage;
import pomPages.LoginPage;

public class RegistrationTest extends BaseClass {

	@Test
	public void registrationOperation() throws Exception {

	}

	@Test(dependsOnMethods = "registrationOperation")
	public void loginOperation() throws Exception {
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,5000);");
		driver.findElement(By.xpath("//a[@id='cmdSignIn']")).click();
		String email = eutil.getSingleCellDataFromExcel("Register", 1, 1);
		String password = eutil.getSingleCellDataFromExcel("Register", 1, 2);
		LoginPage login = new LoginPage(driver);
		login.loginOperation(email, password);
		driver.findElement(By.xpath("//button[text()='Later']")).click();	    
	}


	@Test
	public void agentDetails() throws InterruptedException, EncryptedDocumentException, IOException {
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,5000);");
		driver.findElement(By.xpath("//a[@id='cmdSignIn']")).click();
		String email = eutil.getSingleCellDataFromExcel("Register", 1, 1);
		String password = eutil.getSingleCellDataFromExcel("Register", 1, 2);
		LoginPage login = new LoginPage(driver);
		login.loginOperation(email, password);

		DashboardPage dp = new DashboardPage(driver);
		dp.selectAgentsFromTeam();
		AgentPage ap = new AgentPage(driver);
		int num = jUtil.generateRandomNumbers(1000);

		String agentName = eutil.getSingleCellDataFromExcel("Agent", 1, 0);
		String agentMobile = eutil.getSingleCellDataFromExcel("Agent", 1, 1);
		String agentEmail = eutil.getSingleCellDataFromExcel("Agent", 1, 2);
		String agentPassword= eutil.getSingleCellDataFromExcel("Agent", 1, 3);
		ap.agentOperation(agentName+num, agentMobile, num+agentEmail, agentPassword);
		String expectedmsg="Agent Added Successfully!";
		WebElement element=driver.findElement(By.xpath("//p[text()='Agent Added Successfully!']"));
		String actualmsg= element.getText();
		if(actualmsg.contains(expectedmsg)) {
			System.out.println("agent details added sucessfully");
		}
		else {
			System.out.println("agent details not added sucessfully");	
		}
		driver.findElement(By.xpath("//button[text()='OK']")).click();
		dp.selectCallList();
	}

}


