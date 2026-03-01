package com.app.junit;

import org.junit.Ignore;
import org.junit.Test;

public class TestPrio {
	
	@Test
	public void user() {
		System.out.println("user");
	}
	@Test
	public void login() {
		System.out.println("login");
	}
	
	@Ignore
	@Test
	public void pass() {
		System.out.println("pass");
	}

}
