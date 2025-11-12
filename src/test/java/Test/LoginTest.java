package Test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;

import Base.TestBase;
import Home.HomeTest;
import Page.TestPage;

public class LoginTest extends TestBase {
	WebDriver driver;
TestPage pg;
TestBase base;
HomeTest homepg;
public LoginTest(WebDriver driver) {
	this.driver=driver;
}
@BeforeClass
public void LoginTest() {
	pg.setsignup("Signup");
	pg.setuname("Zuhra");
	pg.setpasswrd("zuhra");
	pg.setclkbtn();
}
}
	


