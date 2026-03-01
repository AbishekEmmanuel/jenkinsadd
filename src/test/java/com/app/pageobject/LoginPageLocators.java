package com.app.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.app.base.Base;

public class LoginPageLocators extends Base {
	
	public static WebElement getUsername() {
		return driver.findElement(By.id("username"));
		
	}
	
	public static WebElement getPassword() {
		return Base.getElement(By.id("password"));
		
	}
	
	public static WebElement getloginButton() {
		return driver.findElement(By.id("login"));
		
	}

}
