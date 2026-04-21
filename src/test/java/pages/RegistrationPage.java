package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class RegistrationPage extends BasePage {
	
	    WebDriver driver;

	    public RegistrationPage(WebDriver driver){
	        this.driver = driver;
	    }

	    By fristName = By.xpath("//input[@placeholder='First Name *']");
	    By lastName= By.xpath("//input[@placeholder='Last Name *']");
	    By Email = By.name("email");
	    By phone=By.xpath("//input[@placeholder='Your Phone *']");
	    By password=By.xpath("//input[@id='password']");
	    By conPassWord=By.xpath("//input[@id='cpassword']");
	    By registrationButton=By.xpath("//input[@name='patsub1']");

	    public void EnterfristName(String user){
	        driver.findElement(fristName).sendKeys(user);
	    }

	    public void EnterlastName(String pass){
	        driver.findElement(lastName).sendKeys(pass);
	    }
	    
	    public void EnterEmail(String pass){
	        driver.findElement(Email).sendKeys(pass);
	    }
	    
	    public void EnterPhone(String pass){
	        driver.findElement(phone).sendKeys(pass);
	    }
	    
	    public void EnterPassword(String pass){
	        driver.findElement(password).sendKeys(pass);
	    }
	    
	    public void EnterConfirmPassword(String pass){
	        driver.findElement(conPassWord).sendKeys(pass);
	    }

	    public void clickRegistrationButton(){
	        driver.findElement(registrationButton).click();
	    }
	

}
