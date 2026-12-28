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
		rp.enterPhone("8130880124");
		rp.enterDOB("01122004");
		rp.enterCountry("India");
		rp.enterState("Delhi");
		rp.enterGender("Female");
		rp.enterTools("JIRA", "Git");
		rp.enterSkills("Selenium","TestNG","Maven");
		rp.enterExperience(7);
		rp.uploadFile("src/test/resources/Harshita_Aery_QA_Engineer.pdf");
		rp.acceptTerms();
		rp.clickSubmit();
	}

	@Test
	public void formNewAddedTest() {
		RegistrationPage rp = new RegistrationPage(driver);

		rp.enterExperience(7);
	}
}
