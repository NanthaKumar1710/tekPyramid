package com.spotify.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	
	@FindBy(xpath = "//button[text()='Sign up']")
	private WebElement siginBtn;
	
	@FindBy(xpath = "//span[text()='Log in']")
	private WebElement loginBtn;
	
	@FindBy(xpath = "//span[@data-encore-id='text']/ancestor::button[@data-encore-id='buttonTertiary']")
	private WebElement profileIcon;
	
	@FindBy(xpath = "//span[text()='Log out']/..")
	private WebElement logoutBtn;
	
	@FindBy(xpath =  "//input[@aria-label='What do you want to play?']" )
	private WebElement searchTextField;
	
	@FindBy(partialLinkText = "Artists")
	private WebElement artistsLink;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getSiginBtn() {
		return siginBtn;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public WebElement getProfileIcon() {
		return profileIcon;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	public WebElement getSearchTextField() {
		return searchTextField;
	}
	
	public WebElement getArtistsLink() {
		return artistsLink;
	}

	public void logout() {
		Actions act = new Actions(driver);
		act.moveToElement(profileIcon).perform();
		act.moveToElement(logoutBtn).click().perform();
	}
	
}
