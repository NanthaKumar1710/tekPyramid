package com.spotify.searchName;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.spotify.genericUtility.baseClass.BaseClass;
import com.spotify.genericUtility.fileutility.ExcelUtility;
import com.spotify.objectRepository.HomePage;

//@Listeners(com.spotify.genericUtility.listeners.ListenerImpClass.class)
public class SearchArtistName extends BaseClass {

	@Test(dataProvider = "getData")
	public void artistName(String search_name, String artistName) throws Throwable {

		ExcelUtility eLib = new ExcelUtility();

		/* Search for the artist name and select the artist */
		HomePage hp = new HomePage(driver);
		Actions act = new Actions(driver);
		Thread.sleep(2000);
		if (driver.getTitle().equals("Where Your Music is Everything – Spotify for Artists")) {
			driver.navigate().back();
		}
		act.moveToElement(hp.getSearchTextField()).click().perform();
		hp.getSearchTextField().sendKeys(search_name);
		hp.getArtistsLink().click();
		if (driver.getTitle().equals("Where Your Music is Everything – Spotify for Artists")) {
			driver.navigate().back();
		}
		driver.findElement(By.xpath("//span[text()='Artist']/../../../../../../..//span[text()='" + artistName + "']"))
				.click();

		if (driver.getTitle().equals("Where Your Music is Everything – Spotify for Artists")) {
			driver.navigate().back();
		}
		Thread.sleep(5000);

		/* Print first five songs name into excel file */
		List<WebElement> songName = driver
				.findElements(By.xpath("//div[@aria-colindex='2']/descendant::div[@class='hb8C1VAjyUg0VMxrwpix']"));
		Thread.sleep(3000);
		System.out.println("s:" + songName.size());
		int lastRowNum = eLib.getRowCount("list") + 1;
		int i = 0;
		for (WebElement song : songName) {

			String data = song.getText();
			System.out.println(data);
			eLib.setDataIntoExcel("list", lastRowNum + i, 0, data);
			i++;
		}

		/* Print first five songs numOfList into excel file */
		List<WebElement> numOfList = driver.findElements(
				By.xpath("//div[@aria-colindex='1']/following-sibling::div[@aria-colindex='3']/descendant::div"));
		int k = 0;
		System.out.println("l:" + numOfList.size());
		for (WebElement listener : numOfList) {
			String data = listener.getText();
			System.out.println(data);
			eLib.setDataIntoExcel("list", lastRowNum + k, 1, data);
			k++;
		}

		/* Play the song */
		driver.findElement(By.xpath("//div[@data-testid='action-bar-row']/descendant::button[1]")).click();
	}

	@DataProvider
	public Object[][] getData() throws Throwable {

		ExcelUtility eLib = new ExcelUtility();
		int rowcount = eLib.getRowCount("spotify");
		int cellcount = eLib.getCellCount("spotify");
		Object[][] objArr = new Object[rowcount][cellcount];
		for (int i = 0; i < rowcount; i++) {
			for (int j = 0; j < cellcount; j++) {
				objArr[i][j] = eLib.getDataFromExcel("spotify", i + 1, j);
			}
		}
		return objArr;
	}
}
