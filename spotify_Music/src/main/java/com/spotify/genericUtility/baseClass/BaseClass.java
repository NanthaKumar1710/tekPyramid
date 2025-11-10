package com.spotify.genericUtility.baseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.spotify.genericUtility.databaseutility.DataBaseUtility;
import com.spotify.genericUtility.fileutility.ExcelUtility;
import com.spotify.genericUtility.fileutility.FileUtility;
import com.spotify.genericUtility.fileutility.JsonUtility;
import com.spotify.objectRepository.HomePage;
import com.spotify.objectRepository.LoginPage;
import com.spotiy.gernericUtility.webDriverUtility.JavaUtility;
import com.spotiy.gernericUtility.webDriverUtility.WebDriverUtility;

/**
 * @author Manikandan
 * 
 *         This BaseClass contains all Pre-conditions and post-conditions
 */
public class BaseClass {

	public DataBaseUtility dbLib = new DataBaseUtility();
	public FileUtility fLib = new FileUtility();
	public ExcelUtility eLib = new ExcelUtility();
	public JsonUtility jsLib = new JsonUtility();
	public JavaUtility jLib = new JavaUtility();
	public WebDriverUtility wbLib = new WebDriverUtility();

	public WebDriver driver;
	public static WebDriver sDriver;

	@BeforeSuite
	public void configBS() {
		dbLib.getDbconnection();
	}

	@BeforeClass
	public void configBC() throws Throwable {
		String BROWSER = System.getProperty("browser", fLib.getDataFromPropertiesFile("browser"));

		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new ChromeDriver();
		} else {
			driver = new ChromeDriver();
		}
		String URL = fLib.getDataFromPropertiesFile("url");
		sDriver = driver;
		driver.manage().window().maximize();
		wbLib.WaitForPageLoad(driver);
		driver.get(URL);

	}
	
	@BeforeMethod(enabled = false)
	public void configBM() throws Throwable {
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		HomePage hp = new HomePage(driver);
		hp.getLoginBtn().click();
		LoginPage lp = new LoginPage(driver);
		lp.LoginToApp(USERNAME);
		wbLib.WaitFirElementPresent(driver, hp.getSearchTextField());
		
	}
	
	@AfterMethod(enabled = false)
	public void configAM() {
		HomePage hp = new HomePage(driver);
		hp.logout();
	}

	@AfterClass
	public void configAC() {
		driver.quit();
	}

	@AfterSuite
	public void configAS() {
		dbLib.closeDbconnection();
	}
}
