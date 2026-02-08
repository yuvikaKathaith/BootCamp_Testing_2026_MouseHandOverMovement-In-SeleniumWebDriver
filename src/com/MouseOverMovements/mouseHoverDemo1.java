//1. use testNg framework
//2. user can choose any browser based on this interest
//3. URL should be https://www.spicejet.com
//4. Move handover on "Add-ons"
//5. Print content present in Add-ons
//6. Click on "Student Discount"
//7. As a tester observe Windows Handle concept
//8. Click on "Terms and Conditions"
//9. Read the data
//10. Take Screenshot where ever required
//11. Push the above code using git bash
//12. Run and validate through CI-CD using jenkins
package com.MouseOverMovements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import library.Reusability;
import utility.Helper;

public class mouseHoverDemo1 {
	WebDriver driver;
	WebDriver wait;
	
	@BeforeTest
	public void setup() {
		driver = Helper.startBrowser("Chrome");
	}
	
	@Test
	public void mouseHoverTest() throws Exception {

		driver.get("https://www.spicejet.com/");
		Thread.sleep(5000);
		Reusability.capturedScreenShot(driver, "1_Launch_Application");

		Actions action = new Actions(driver);
		WebElement addons = driver.findElement(By.xpath("//div[text()='Add-ons']"));
		action.moveToElement(addons).perform();
		Thread.sleep(3000);

		List<WebElement> addOnLinks = driver.findElements(By.xpath("//div[text()='Add-ons']/following::div//a"));

		System.out.println("Add-ons options are:");
		for (WebElement ele : addOnLinks) {
			System.out.println(ele.getText());
		}

		driver.findElement(By.xpath("//div[text()='Student Discount']")).click();
		Thread.sleep(3000);
		Reusability.capturedScreenShot(driver, "2_Student_Discount_Clicked");

	}

		@AfterTest
		public void teardown() {
			driver.quit();
		}

}
