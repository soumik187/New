package Day1;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MyFirstTestCase {

	WebDriver driver;
	@Test(priority = 1)
	
	void openapp() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://flipkart.com");
		driver.manage().window().maximize();
	}
	
	@Test(priority = 2)
	void TestLogo() {
		boolean status = driver.findElement(By.xpath("(//img[contains(@alt,'Shopify')])[1]")).isDisplayed();
		System.out.println("logo displayed..."+status);
	}
	
	@Test(priority =3)
	void Login() {
		driver.findElement(By.xpath("(//a[contains(@aria-label,'External source: Start for free')][normalize-space()='Start for free'])[1]")).click();
	
	}
	
}
