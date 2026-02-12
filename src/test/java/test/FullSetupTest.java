package test;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import GenricUtility.BaseClass;
import pomPages.CSVUploadPage;
import pomPages.DashboardPage;
import pomPages.LoginPage;

public class FullSetupTest extends BaseClass {
	@Test
	public void csvupload() throws EncryptedDocumentException, IOException, InterruptedException {
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,5000);");
		driver.findElement(By.xpath("//a[@id='cmdSignIn']")).click();
		String email = eutil.getSingleCellDataFromExcel("Register", 1, 1);
		String password = eutil.getSingleCellDataFromExcel("Register", 1, 2);
		LoginPage login = new LoginPage(driver);
		login.loginOperation(email, password);
		DashboardPage dp = new DashboardPage(driver);
		dp.selectCallList();
		CSVUploadPage csv=new CSVUploadPage();
		csv.csvuploadOperation(password, password, email, password);
		csv.getFileTextFeild();
		csv.getNameTextFeild();
		csv.getSelectTextFeild();
		csv.getSelectallTextFeild();
		csv.getUploadTextFeild();
	}

}
