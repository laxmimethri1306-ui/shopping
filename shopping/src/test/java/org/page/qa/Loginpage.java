package org.page.qa;

import java.io.IOException;

import org.base.qa.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage extends BaseTest {

	public Loginpage() throws IOException {
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//input[@type='text']")
	private WebElement username;
	
	@FindBy(name = "password")
	private WebElement password;
	
	@FindBy(xpath = "//button[text()='Submit']")
	private WebElement submitButton;
	
	
	public void userName()
	{
		username.sendKeys("student");
	}
	

	public void paswordField() {
		password.sendKeys("Password123");
	}

	public void loginBtn() {
		
		submitButton.click();
	}


	
	}

