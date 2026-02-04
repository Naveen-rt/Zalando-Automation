package org.pom;

import org.baseclass.Baseclass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkoutpom extends Baseclass {
	public Checkoutpom() {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//span[text()='Go to checkout']")
	private WebElement checkoutBtn;
	
	@FindBy(xpath="//span[text()='No preference']")
	private WebElement preference;
	
	@FindBy(xpath="//label[@for='register.newsletter']")
	private WebElement squareBtn;
	
	@FindBy(xpath="//span[text()='Continue']")
	private WebElement continueBtn;
	
	
	
	
	
	
	
	
	public WebElement checkoutBtn() {
		return checkoutBtn;
	}
	
	public WebElement preference() {
		return preference;
	}
	
	public WebElement squareBtn() {
		return squareBtn;
	}
	
	public WebElement continueBtn() {
		return continueBtn;
	}
	
	
	
	public void checkoutfunc() throws Exception {
		urllaunch("https://www.zalando.co.uk/");
		Thread.sleep(4000);
		cookies();
		Addtocartpom apom1=new Addtocartpom();
		apom1.testAddToCart();
		Thread.sleep(3000);
		
		Checkoutpom cpom = new Checkoutpom();
		cpom.checkoutBtn().click();
		Thread.sleep(2000);
		
//		Registerdirpom rpom3 = new Registerdirpom();
//		rpom3.Registerdirfunc();
//		
//		Thread.sleep(3000);

//		rpom3.Register().click();
//		rpom3.email().sendKeys("aravind25@gmail.com");
//		rpom3.continuebtn().click();
//		rpom3.password().sendKeys("55555");
//		rpom3.Firstname().sendKeys("Naveen");
//		rpom3.Lastname().sendKeys("Aravind");
//		rpom3.Register1().click();
		
//		cpom.preference().click();
//		cpom.squareBtn().click();
//		cpom.continueBtn().click();
		
		
		
	}
	
}
