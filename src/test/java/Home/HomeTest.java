package Home;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomeTest {
	WebDriver driver;
	public void HomeTest(WebDriver driver) {
		this.driver=new ChromeDriver();
		}
	public void sethomepg(String Home) {
		WebElement homepg=driver.findElement(By.xpath("Home"));
		homepg.clear();
		homepg.click();
	}
}
