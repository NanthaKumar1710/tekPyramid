package com.spotify.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

	@FindBy(xpath = "//input[contains(@id,'username')]")
	private WebElement userNameTextFiled;

	@FindBy(id = "username")
	private WebElement userText;

	@FindBy(xpath = "//span[text()='Continue']/..")
	private WebElement continueBtn;

	@FindBy(xpath = "//span[text()='Log in']/..")
	private WebElement loginBtn;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public WebElement getUserText() {
		return userText;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public WebElement getUserNameTextFiled() {
		return userNameTextFiled;
	}

	public WebElement getContinueBtn() {
		return continueBtn;
	}

	public void LoginToApp(String username) {

		userNameTextFiled.sendKeys(username);
		continueBtn.click();

	}

}
