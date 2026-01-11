package com.pageobjectmanager;

import com.pageobjectmodel.CartPage;
import com.pageobjectmodel.DetailsPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.SearchPage;
import com.pageobjectmodel.Youtube;
import com.utility.FileReaderManager;
import com.utility.ReadExcelData;

public class PageObjectManager {
	
	private LoginPage loginPage;
	private FileReaderManager fileReader;
	private static PageObjectManager PageObjectManager;
	private SearchPage searchpage;
	private CartPage cartpage;
	private DetailsPage detailspage;
	private ReadExcelData readExcelData;
	private Youtube youtube;
	
	
	public Youtube getYoutube() {
		if(youtube == null) {
			youtube = new Youtube();
		}
		return youtube;
	}
	public ReadExcelData getReadExcelData() {
		if(readExcelData == null) {
			readExcelData = new ReadExcelData();
		}
		return readExcelData;
	}
	public DetailsPage getDetailspage() {
		if(detailspage == null) {
			detailspage = new DetailsPage();
		}
		return detailspage;
	}
	public LoginPage getLoginPage() {
		if(loginPage == null) {
			loginPage = new LoginPage();
		}
	    return loginPage;
	}
	public FileReaderManager getFileReader() {
		if(fileReader == null) {
			fileReader = new FileReaderManager();
		}
		return fileReader;
	}
	public static PageObjectManager getPageObjectManager() {
		if(PageObjectManager == null) {
			PageObjectManager = new PageObjectManager();
		}
		return PageObjectManager;
	}
	public SearchPage getSearchpage() {
		if (searchpage == null){
			searchpage = new SearchPage();
		}
		return searchpage;
	}
	
	public CartPage getCartpage() {
		if(cartpage == null) {
			cartpage = new CartPage();
		}
		return cartpage;
	}
	
	
	
	

}
