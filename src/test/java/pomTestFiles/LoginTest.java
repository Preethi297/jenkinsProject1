package pomTestFiles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest {
	 WebDriver driver;
	 LoginPage loginP;

	    @BeforeMethod
	    void setUp() {
	        driver = new ChromeDriver();
	        loginP = new LoginPage(driver);	
	        driver.manage().window().maximize();
	        driver.get("https://www.saucedemo.com/");
	        
	    }

	    @Test
	    void ValidLogin() {
	        loginP.login("standard_user", "secret_sauce");
	        String backpack = driver.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
	        Assert.assertEquals(backpack, "Sauce Labs Backpack");
	    }

	    @Test
	    void inValidLoginWithoutUN() {
	        loginP.enterPass("Shridhar");
	        loginP. lgnButtonClick();
	        Assert.assertEquals(loginP.getError(), "Epic sadface: Username is required");
	    }

	    @Test
	    void loginTest() {
	        loginP.login("standard_user", "secret_sauce");
	        String prdName = driver.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
	        Assert.assertEquals(prdName, "Sauce Labs Backpack");
	    }


	    @AfterMethod
	    void tearDown() {
	        driver.quit();
	    }
}