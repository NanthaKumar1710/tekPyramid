package invoice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NoCRM {

	@Test
	public void invoice() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.nocrm.io/");
		
		driver.findElement(By.partialLinkText("Login")).click();
		
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("mani12@gmail.com");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("ManikandanMK01");
		driver.findElement(By.xpath("//input[@value='Sign in']")).click();
				
	}
}
