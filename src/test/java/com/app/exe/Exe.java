package com.app.exe;

import org.junit.Test;

import com.app.base.Base;
import com.app.pageexe.BookAHotelPageExe;

public class Exe extends BookAHotelPageExe {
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
