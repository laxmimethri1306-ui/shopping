package org.test.qa;

import java.io.IOException;
import java.time.Duration;


import org.base.qa.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.page.qa.Loginpage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class Logintest extends BaseTest {

	Loginpage gl;
	

	public Logintest() throws IOException {
		super();

	}

	@BeforeMethod
	public void readData() throws IOException {

		start();

		gl = new Loginpage();

	}

	@Test
	public void TC_001() {

		gl.userName();
		gl.paswordField();
		gl.loginBtn();

		//System.out.println("userName :" + userName);
		//System.out.println("password :" + password);
		//driver.navigate().to("https://practicetestautomation.com/practice-test-login/");

		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		//wait.until(ExpectedConditions.titleContains("Home"));
		System.out.println("Login Successful");

		String actualTitle = driver.getTitle();

		String expectedTitle = "Logged In Successfully | Practice Test Automation";

		Assert.assertEquals(actualTitle, expectedTitle);
	}

	@AfterMethod
	public void tearDown() {

		driver.quit();

	}

}
