package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestPage {
	WebDriver driver;
		public void TestPage(WebDriver driver) {
			this.driver=new ChromeDriver();
	}
		public void setsignup(String signup) {
			WebElement sgnup=driver.findElement(By.xpath("Sign up"));
			sgnup.clear();
			sgnup.click();
		}
		public void setuname(String username) {
			WebElement uname=driver.findElement(By.xpath("//input[@id='loginusername']"));
			uname.clear();
			uname.sendKeys("Username");
	}
		public void setpasswrd(String password ) {
			WebElement passwrd=driver.findElement(By.xpath("//input[@id='loginpassword']"));
			passwrd.clear();
			passwrd.sendKeys("Password");
			}
		public void setclkbtn() {
			WebElement clkbtn=driver.findElement(By.xpath("Log in"));
			clkbtn.clear();
			clkbtn.click();
		}
}
