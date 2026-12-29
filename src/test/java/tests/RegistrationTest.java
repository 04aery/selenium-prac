package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.RegistrationPage;

public class RegistrationTest extends BaseTest {

	@BeforeMethod
	public void open() {
		LoginPage lp = new LoginPage(driver);
		lp.enterUsername("vibe coded UI");
		lp.enterPassword("givemethejob");
		lp.clickLogin();
		System.out.println("Title of the page is: " + driver.getTitle());
		Assert.assertTrue(lp.isLoggedIn(), "Login did not reach the dashboard");

	}

	@Test
	public void formHappyFlow() {
		RegistrationPage rp = new RegistrationPage(driver);

		rp.enterFirstName("Harshita");
		rp.enterLastName("Aery");
		rp.enterEmail("aeryharshita61@gmail.com");
		rp.enterPhone("8130880124");
		rp.enterDOB("01122004");
		rp.enterCountry("India");
		rp.enterState("Delhi");
		rp.enterGender("Female");
		rp.enterTools("JIRA", "Git");
		rp.enterSkills("Selenium","TestNG","Maven");
		rp.enterExperience(7);
		rp.uploadFile("src/test/resources/Harshita_Aery_QA_Engineer.pdf");
		rp.enterComment("Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.");
		
		rp.clickSubmit();
		Assert.assertTrue(rp.checkSubmit(), "Successful submit message was not displayed");
	}

	@Test
	public void formNewAddedTest() {
		RegistrationPage rp = new RegistrationPage(driver);

		rp.enterExperience(7);
	}
}
