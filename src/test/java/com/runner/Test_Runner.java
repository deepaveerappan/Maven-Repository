package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;
import com.utility.ReadExcelData;

public class Test_Runner extends Base_Class {
       public static void main(String[] args) {
    	   browserLaunch(PageObjectManager.getPageObjectManager().getFileReader().getDataproperty("browser"));
   	       launchurl(PageObjectManager.getPageObjectManager().getFileReader().getDataproperty("URL"));
   	       PageObjectManager.getPageObjectManager().getYoutube().youtubepage();
//     	    PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
//   		    PageObjectManager.getPageObjectManager().getSearchpage().search();
//   		    PageObjectManager.getPageObjectManager().getCartpage().cart();
//   		    PageObjectManager.getPageObjectManager().getDetailspage().details();
    	               
	}

}
