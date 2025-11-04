package stepdefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ActtimeLogin {
	WebDriver driver;

@Given("User should be present in {string}")
public void user_should_be_present_in(String url) {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get(url);
    
}

@When("User enters valid username like {string}")
public void user_enters_valid_username_like(String username) {
	driver.findElement(By.name("username")).sendKeys(username);
    
}

@And("user enters valid password like {string}")
public void user_enters_valid_password_like(String password){
	driver.findElement(By.name("pwd")).sendKeys(password);
}

@And("click on login button")
public void click_on_login_button() {
	driver.findElement(By.xpath("//div[text()='Login '] ")).click();
    
}

@Then("home page should be displayed")
public void home_page_should_be_displayed() {
	WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
	Boolean res = wait.until(ExpectedConditions.urlContains("submit_tt.do"));
	Assert.assertTrue(res);
	System.out.println("sucessfully logined");  
}
}
