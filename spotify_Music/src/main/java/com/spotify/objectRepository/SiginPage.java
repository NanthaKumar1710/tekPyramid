package com.spotify.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SiginPage {
WebDriver driver;
	
	@FindBy(id = "username")
	private WebElement userNameTextFiled;
	
	@FindBy(id = "new-password")
	private WebElement passwordTextField;
	
	@FindBy(id = "displayName")
	private WebElement nameTextField;
	
	
}
