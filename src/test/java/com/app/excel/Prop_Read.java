package com.app.excel;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class Prop_Read {
	public static void main(String[] args) {
		prop_read_reuse("url");
	}

	public static void prop_read() {
		try {
			FileReader read = new FileReader(new File("src/test/resources/TestData/config.properties"));
			Properties prop = new Properties();
			prop.load(read);
			System.out.println(prop.getProperty("url"));

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static String prop_read_reuse(String data) {
		String value = null;

		try {
			FileReader read = new FileReader(new File("src/test/resources/TestData/config.properties"));
			Properties prop = new Properties();
			prop.load(read);
			value = prop.getProperty(data);
			System.out.println(value);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return value;
	}

}
