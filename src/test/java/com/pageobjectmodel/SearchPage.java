package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.SearchPageInterfaceElements;

public class SearchPage extends Base_Class implements SearchPageInterfaceElements{
	
	@FindBy (partialLinkText = laptop_partialLinkText)
	private WebElement laptop;
	
	//@FindBy (xpath = sonyLaptop_xpath)
	//private WebElement sonyLaptop;
	
	@FindBy (xpath = AddToCart_xpath)
	private WebElement AddToCart;
	
	public SearchPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void search() {
		scrollIntoView(laptop);
		setImplicitWait(20);
		clickOnElemet(laptop);
		setImplicitWait(20);
		//clickOnElemet(sonyLaptop);
		setImplicitWait(20);
		clickOnElemet(AddToCart);
        getAlertText();
		handleAlert("accept");
	}

}
