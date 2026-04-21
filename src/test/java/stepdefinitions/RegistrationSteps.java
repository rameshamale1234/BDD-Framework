package stepdefinitions;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import base.BasePage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.RegistrationPage;

public class RegistrationSteps {
    WebDriver driver = BasePage.getDriver();
	RegistrationPage registrationPage =new RegistrationPage(driver);
	
	@Given("user is on registration page")
	public void user_is_on_registration_page() {
		driver.get("http://localhost/hospital-management-system-master/");
		registrationPage.EnterfristName("Ramesh");
	}
	@When("user enters registration details")
	public void user_enters_registration_details(DataTable dataTable ) {
	    Map<String, String> data = dataTable.asMap(String.class, String.class);
	    registrationPage.EnterfristName(data.get("firstName"));
	    registrationPage.EnterlastName(data.get("lastName"));
	    registrationPage.EnterEmail(data.get("email"));
	    registrationPage.EnterPhone(data.get("phoneNo"));
	    registrationPage.EnterPassword(data.get("password"));
	    registrationPage.EnterConfirmPassword(data.get("confirm"));
	}
	@When("user clicks on registration button")
	public void user_clicks_on_registration_button() {
		registrationPage.clickRegistrationButton();
	}
	@Then("user should navigate to patient dashboard page")
	public void user_should_navigate_to_patient_dashboard_page() {
	    
	}

	

}
