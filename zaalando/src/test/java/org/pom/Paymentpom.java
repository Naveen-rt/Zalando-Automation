package org.pom;

import org.baseclass.Baseclass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Paymentpom extends Baseclass{
	public Paymentpom() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='PayPal']")
	private WebElement payPal;
	
	@FindBy(xpath="//span[text()='Next']")
	private WebElement nextBtn;
	
	
	@FindBy(xpath="//div[@class='_0-kZpW']")
	private WebElement check;
	
	
	
	
	
	public WebElement payPal() {
		return payPal;
	}
	
	public WebElement nextBtn() {
		return nextBtn;
	}
	
	public WebElement check() {
		return check;
	}
		
	
	
	
	public void paymentfunc() throws Exception {
		urllaunch("https://www.zalando.co.uk/");
		Thread.sleep(4000);
		cookies();
		Addtocartpom apom2=new Addtocartpom();
		apom2.testAddToCart();
		Thread.sleep(5000);
//		 { 
//		 int times = 6;	
//		 for(int i=0; i<times; i++) {
//		     tab();
//		 }
//		 Thread.sleep(3000);
//		     enter();
//		 }
//
//		Thread.sleep(3000);
		
		Checkoutpom cpom6=new Checkoutpom();
		cpom6.checkoutfunc();
		Thread.sleep(3000);
		
		Registerpom rpom6=new Registerpom();
		rpom6.Registerfunc();
		Thread.sleep(3000);
		
		Addresspom apom1=new Addresspom();
		apom1.Addressfunc();
		Thread.sleep(3000);
		
		Paymentpom ppom=new Paymentpom();
		ppom.payPal();
		ppom.check();
		
		
	}
	
}



//main-content
