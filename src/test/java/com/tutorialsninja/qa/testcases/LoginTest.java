package com.tutorialsninja.qa.testcases;

//import java.time.Duration;
import java.util.Date;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.pages.AccountPage;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.LoginPage;
import com.tutorialsninja.qa.utils.Utilities;
//@Test(groups = {"smoke", "regression"})
//mvn test -Dgroups="smoke,regression"

public class LoginTest extends Base{
	
	LoginPage loginPage;
	
	public LoginTest(){
		super();
	}
	
	public WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		driver=initializeBrowserAndOpenApplicationURL(prop.getProperty("browser"));
		HomePage homePage=new HomePage(driver);
		homePage.clickOnMyAccount();
	    loginPage=homePage.selectLoginOption();
		//driver.findElement(By.xpath("//span[text()='My Account']")).click();
		//driver.findElement(By.linkText("Login")).click();
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
    
	
	
	@Test(groups = {"smoke", "regression"})
	public void login_rs() {
		System.out.println("this login test is related with smoke and regression test");
	}
	
	
	@Test(groups = {"smoke"})
	public void login_s() {
		System.out.println("this login test is related with smoke test");
	}
	
	@Test(groups = {"regression"})
	public void login_r() {
		System.out.println("this login test is related with regression test");
	}
	
	
	public String generateTimeStamp() {
		
		Date date=new Date();
		return date.toString().replace(" ", "_").replace(":", "_");
	}
}