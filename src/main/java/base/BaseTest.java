package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	protected WebDriver driver; //so any other class in other packages can't change it (good practice)

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver(); //opens a new Chrome window and stores its controller.
		driver.manage().window().maximize(); //each method is called on what the previous one returned, called method chaining
		driver.get("https://04aery.github.io/random-UI-for-automation-prac/");
	}
	
	@AfterMethod(alwaysRun = true) //in case driver.get fails, testNG can skip driver.quit, we don't want that, we want to quit in call cases
	public void tearDown() {
		if (driver != null) //only quit if driver exists
		{
			driver.quit();
		}
	}
}
