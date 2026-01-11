package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.junit.Assert;

public class FileReaderManager {
	private static FileInputStream fileInputStream;
	private static Properties property;
	
	public static void setupProperty() {
		File file = new File("C:\\Users\\user\\eclipse-workspace\\Maven_Project\\src\\main\\resources\\TestData.properties");
		try {
			fileInputStream = new FileInputStream(file);
			property= new Properties();
			property.load(fileInputStream);	
		} catch (FileNotFoundException e) {
		Assert.fail("ERROR: OCCURED DURING FILE LOADING");
		}catch(Exception e) {
		Assert.fail("ERROR: OCCURED DURING FILE READING");
		}
	}
	public static String getDataproperty(String Value) {
		setupProperty();
		String data = property.getProperty(Value);
		return data;
	}
	
	//this is to check that this file is working properly or not
	public static void main(String[] args) {
		System.out.println(getDataproperty("browser"));
	}

}
