package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.YoutubeInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class Youtube extends Base_Class implements YoutubeInterfaceElements {
	
	@FindBy(xpath = search_xpath)
	private WebElement search;
	
	@FindBy(xpath = searchbtn_xpath)
	private WebElement searchbtn;
	
	public Youtube() {
		PageFactory.initElements(driver, this);
	}
	
	
	public void youtubepage() {
		//setExplicitWait(search, 20);
		clickOnElemet(search);
		passvalues(search,PageObjectManager.getPageObjectManager().getReadExcelData().getParticularCellData(0, 0));
		clickOnElemet(searchbtn);
		
	}


}
