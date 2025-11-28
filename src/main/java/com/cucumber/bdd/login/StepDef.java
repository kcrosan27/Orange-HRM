package com.cucumber.bdd.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef {
	WebDriver driver;
	@Given("Open any browser")
	public void open_any_browser() {
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	   
	}

	@Given("Go to the application with link")
	public void go_to_the_application_with_link() {
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  try {
	        Thread.sleep(3000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	   
	}

	@When("Put valid user")
	public void put_valid_user() {
	    driver.findElement(By.xpath("//*[@name='username']")).sendKeys("Admin");
	    try {
	        Thread.sleep(3000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	
	}

	@When("Put valid password")
	public void put_valid_password() {
		driver.findElement(By.xpath("//*[@name='password']")).sendKeys("admin123");
		try {
	        Thread.sleep(3000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	}
	   
	
	@When("Press login button")
	public void press_login_button() {
		driver.findElement(By.xpath("//*[@type='submit']")).click();
		try {
	        Thread.sleep(3000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
		
	   
	}

	@Then("Login should pass and can see logout button")
	public void login_should_pass_and_can_see_logout_button() {
		driver.findElement(By.xpath("//*[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")).click();
		Boolean status =	driver.findElement(By.xpath("//*[@class='oxd-userdropdown-link']")).isDisplayed();
				
				System.out.println("Login passed logout button is visible = " + status);
				
				driver.quit();
				
			}

	@When("Put invalid user")
	public void put_invalid_user() {
		driver.findElement(By.xpath("//*[@name='username']")).sendKeys("gvhhjhjkk");
		try {
	        Thread.sleep(3000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	   
	}

	@When("Put invalid password")
	public void put_invalid_password() {
		driver.findElement(By.xpath("//*[@name='password']")).sendKeys("gvhvghbj");
		try {
	        Thread.sleep(3000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	    
	   
	}

	@Then("Login should fail and can not see logout button")
	public void login_should_fail_and_can_not_see_logout_button() {
		Boolean status;
		try {
			driver.findElement(By.xpath("//*[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")).click();
			status = driver.findElement(By.xpath("//*[@class='oxd-userdropdown-link']")).isDisplayed();
			System.out.println("Logout botton is not visible= " + status);
		
		} catch (Exception e) {
		
		}
		driver.quit();
	     
	}

	@When("Put empty password")
	public void put_empty_password() {
		driver.findElement(By.xpath("//*[@name='password']")).sendKeys("");
		try {
	        Thread.sleep(3000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	    
	   
	}
	
	
}
