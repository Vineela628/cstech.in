package GenricUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class SeleniumUtility {
	public void accessAplication(WebDriver driver,String url) {
		driver.get(url);
	}
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
	public void implictTime(WebDriver driver,int maxTime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
	}
	public void mouseHovering(WebDriver driver,int x,int y) {
		Actions act=new Actions(driver);
		act.moveByOffset(x, y).perform();;
	}
}
