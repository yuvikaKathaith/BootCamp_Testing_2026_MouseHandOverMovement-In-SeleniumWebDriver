package com.MouseOverMovements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import library.Reusability;

public class MouseMovementConcept {
	
	public static void main(String[] args) {
		
		WebDriver driver;
		String url = "https://www.easemytrip.com/";
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		
		Reusability.capturedScreenShot(driver, "1. Launch EaseMyTrip Application");
		
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Login or Signup']")))
				.build().perform();
		
		driver.findElement(By.xpath("//span[normalize-space() = 'Customer Login']")).click();
		Reusability.capturedScreenShot(driver, "1. Logout EaseMyTrip Application");
		
		driver.quit();
	}

}
