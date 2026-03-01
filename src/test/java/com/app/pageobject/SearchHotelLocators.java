package com.app.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SearchHotelLocators extends LoginPageLocators {
	
	public static WebElement getLocation() {
		return driver.findElement(By.id(""));
	}

}
