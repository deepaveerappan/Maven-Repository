package com.testng;

import org.testng.annotations.Test;

import com.base.Base_Class;

public class CrossBrowserLaunch extends Base_Class {
	
	@Test
	private void firefoxBrowser() {
          browserLaunch("firefox");
          launchurl("https://www.youtube.com/");
          System.out.println("BROWSER ID: "+Thread.currentThread().getId());
          browserTerminated();
	}
	@Test
	private void chromeBrowser() {
		browserLaunch("chrome");
        launchurl("https://www.youtube.com/");
        System.out.println("BROWSER ID: "+Thread.currentThread().getId());
        browserTerminated();
	}
	
	@Test
	private void edgeBrowser() {
		browserLaunch("edge");
        launchurl("https://www.youtube.com/");
        System.out.println("BROWSER ID: "+Thread.currentThread().getId());
        browserTerminated();
	}
	

}