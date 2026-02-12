package GenricUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

	public WebDriver driver;
	public PropertiesUtility putil;
	public ExcelUtility eutil;
	public JavaUtility jUtil;
	String url;

	@BeforeMethod
	public void setup() throws Exception {
		putil = new PropertiesUtility();
		eutil = new ExcelUtility();
		jUtil = new JavaUtility();
		url = putil.getDataFromProperties("url");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get(url);
	}
}
