package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.ReadExcelData;

public class DemoRunner {
	
public static void main(String[] args)  {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com");
		
		String userName = ReadExcelData.getParticularCellData(2, 0);
		
		driver.findElement(By.name("email")).sendKeys(userName);
		
		String password = ReadExcelData.getParticularCellData(2,1);
		
		driver.findElement(By.name("pass")).sendKeys(password);
		
		
	}

}
