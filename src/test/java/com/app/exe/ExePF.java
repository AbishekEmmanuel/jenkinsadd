package com.app.exe;

import org.junit.Test;

import com.app.base.Base;
import com.app.pageexe.BookAHotelPageExe;
import com.app.pageexe.LoginPageExePF;

public class ExePF extends LoginPageExePF {
	@Test
	public  void test()
	{
		// Base.launchBrowser("chrome");
		Base.openUrl("https://adactinhotelapp.com/");
		username();
		password();
		loginButton();
	}

}
