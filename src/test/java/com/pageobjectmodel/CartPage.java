package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.CartPageInterfaceElements;


public class CartPage extends Base_Class implements CartPageInterfaceElements {
	
	@FindBy(xpath = cart_xpath)
     private WebElement cart;
	
	@FindBy(xpath = placeOder_xpath)
	private WebElement placeOder;
	
	public CartPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void cart() {
		clickOnElemet(cart);
		setImplicitWait(20);
		takeScreenshot("C:\\Users\\user\\eclipse-workspace\\Maven_Project\\image.png");
		System.out.println("Screenshot taken and stored in file(image)");
		clickOnElemet(placeOder);
	}
}
