package com.app.pageexe;

import com.app.base.Base;
import com.app.pageobject.BookAHotelLocators;
import com.app.pageobject.LoginPageLocators;

public class LoginPageExe extends BookAHotelLocators {
	
	public static void username() {
		Base.type(LoginPageLocators.getUsername(), "Yuvaraj");
	}
	
	public static void password() {
		Base.type(LoginPageLocators.getPassword(), "Auerjwebf");
	}
	
	public static void loginButton() {
		Base.click(LoginPageLocators.getloginButton());
	}

}
