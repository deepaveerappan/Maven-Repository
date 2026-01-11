package com.interfaceelements;

public interface DetailsPageInterfaceElement {
	
	String name_xpath = "//input[@id='name']";
	
	String country_id = "country";
	
	String city_id = "city";
	
	String card_id = "card";
	
	String month_id = "month";
	
	String year_id = "year";
	
	String purchase_xpath = "//button[text()='Purchase']";
	
	String thanku_xpath = "//h2[text()='Thank you for your purchase!']";
	
	String details_xpath = "//p[contains(@class,'muted')]";
	
	String okbtn_xpath = "//button[text()='OK']";
	
	String logout_xpath = "//a[text()='Log out']";
			

}
