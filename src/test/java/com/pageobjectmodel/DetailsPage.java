package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.DetailsPageInterfaceElement;

public class DetailsPage extends Base_Class implements DetailsPageInterfaceElement {
	
	@FindBy(xpath = name_xpath)
     private WebElement name;
     
     @FindBy(id = country_id)
    private WebElement country;
    
    @FindBy(id = city_id)
    private WebElement city;
    
    
    @FindBy(id = card_id )
    private WebElement card;
    
    @FindBy(id = month_id)
    private WebElement month;
    
    @FindBy(id = year_id)
    private WebElement year;
    
    @FindBy(xpath = purchase_xpath)
    private WebElement purchase;
    
    @FindBy(xpath = thanku_xpath)
    private WebElement thanku;
    
    @FindBy(xpath = details_xpath)
    private WebElement details;
    
    @FindBy(xpath = okbtn_xpath)
    private WebElement okbtn;
    
    @FindBy (xpath = logout_xpath)
    private WebElement logout;
    
    public DetailsPage() {
    	PageFactory.initElements(driver, this);
    }
    
    public void details() {
    	//name
    	clickOnElemet(name);
    	passvalues(name, "Arun");
    	//country
    	clickOnElemet(country);
    	passvalues(country, "india");
    	//city
    	clickOnElemet(city);
    	passvalues(city, "chennai");
    	//card
    	clickOnElemet(card);
    	passvalues(card, "876545676574");
    	//month
    	clickOnElemet(month);
    	passvalues(month, "sep");
    	//year
    	clickOnElemet(year);
    	passvalues(year, "2026");
    	//click on purchase btn
    	clickOnElemet(purchase);
    	setImplicitWait(20);
    	//get text
    	text(thanku);
        text(details);
    	//take screenshot
    	takeScreenshot("C:\\Users\\user\\eclipse-workspace\\Maven_Project\\image.png");    
    	System.out.println("Screenshot taken and stored in file(image)");
    	setImplicitWait(10);
    	//click on ok btn
    	clickOnElemet(okbtn);
    	//click on logout;
    	clickByJS(logout);
    	
    }
}
