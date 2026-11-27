package com.tutorialsninja.qa.testcases;



//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.RegisterPage;
import com.tutorialsninja.qa.pages.RegistrationSuccessPage;
import com.tutorialsninja.qa.utils.Utilities;

public class RegisterTest extends Base{
	
	public WebDriver driver;
	 RegisterPage registerPage;
	 RegistrationSuccessPage registrationSuccessPage;
	 
	 public RegisterTest() {
		 super();
	 }
	 
	 @BeforeMethod
	 public void setUp() {
		    driver=initializeBrowserAndOpenApplicationURL(prop.getProperty("browser"));
		    HomePage homePage=new HomePage(driver);
		    homePage.clickOnMyAccount();
		    registerPage= homePage.selectRegisterOption();
			//driver.findElement(By.xpath("//span[text()='My Account']")).click();
		    //driver.findElement(By.linkText("Register")).click();
	 }
	 
	 @AfterMethod
	 public void tearDown() {
		 driver.quit();
	 }
	 
	
	
	@Test(groups = {"smoke", "regression"})
	public void registration_rs() {
		System.out.println("this registration test is related with smoke and regression test");
	}
	
	
	@Test(groups = {"smoke"})
	public void registration_s() {
		System.out.println("this registration test is related with smoke test");
	}
	
	@Test(groups = {"regression"})
	public void registration_r() {
		System.out.println("this registration test is related with regression test");
	}


}
