package com.pageobjectmodel;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.base.Base_Class;
import com.interfaceelements.LoginPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class LoginPage extends Base_Class implements LoginPageInterfaceElements{
	
	@FindBy(id = login_id)
	private WebElement login;
	
	@FindBy(id = username_id)
	private WebElement username;
	
	@FindBy(id = password_id)
	private WebElement password;
	
	@FindBy(xpath = signin_xpath)
	private WebElement signin;
	
	@FindBy(id = title_id)
	private WebElement title;
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
 }
	
	public void validLogin() {
		clickOnElemet(login);
		setImplicitWait(30);
		passvalues(username, PageObjectManager.getPageObjectManager().getFileReader().getDataproperty("username"));
		passvalues(password,PageObjectManager.getPageObjectManager().getFileReader().getDataproperty("password"));
		clickOnElemet(signin);
		setExplicitWait(title,30);
		text(title);
	}
}


