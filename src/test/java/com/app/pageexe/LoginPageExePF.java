package com.app.pageexe;

import com.app.base.Base;
import com.app.pageobject.BookAHotelLocators;
import com.app.pageobject.LoginPageLocators;
import com.app.pageobject.LoginPageLocatorsPF;

public class LoginPageExePF extends LoginPageLocatorsPF {
	
	public static void username() {
		Base.type(new LoginPageExePF().getUsername(), "Yuvaraj");
	}
	
	public static void password() {
		Base.type(new LoginPageExePF().getPassword(), "Auerjwebf");
	}
	
	public static void loginButton() {
		Base.click(new LoginPageExePF().getLogin());
	}

}
