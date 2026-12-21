package com.parabank.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;



public class HomePageTest {

	
		WebDriver driver;
		
		@BeforeMethod
		public void setUp() {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
	}
		
		@Test
		public void verifyTitle() {
			driver.get("https://parabank.parasoft.com/parabank/index.htm");
			String actualTitle = driver.getTitle();
			System.out.println("Actual title is: " + actualTitle);
			String expectedTitle = "ParaBank | Welcome | Online Banking";
			Assert.assertEquals(actualTitle, expectedTitle, "Homepage title is not as expected");
		}

		@AfterMethod
		public void tearDown() {
			if (driver !=null) {
				driver.quit();
			}
			
		}
}
