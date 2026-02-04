package org.pom;

import org.baseclass.Baseclass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Addresspom extends Baseclass{
	public Addresspom() {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//label[@for='delivery-destination-HOME']")
	private WebElement address;
	
	
	@FindBy(id="street-address")
	private WebElement addressLine;
	
	@FindBy(id="text-q6eo2")
	private WebElement addtlInfo;
	
	
	@FindBy(id="postal-code")
	private WebElement postCode;
	
	
	@FindBy(id="address-level2")
	private WebElement city;
	
	@FindBy(xpath="//span[text()='Save']")
	private WebElement saveBtn;
	
	
	@FindBy(id="text-nptyn")
	private WebElement phNumber;
	
	
	public WebElement address() {
		return address;
	}
	
	public WebElement addressLine() {
		return addressLine;
	}
	
	public WebElement addtlInfo() {
		return addtlInfo;
	}
	
	
	public WebElement postCode() {
		return postCode;
	}
	
	
	public WebElement city() {
		return city;
	}
	
	public WebElement saveBtn() {
		return saveBtn;
	}
	
	public WebElement phNumber() {
		return phNumber;
	}
	
	
	public void Addressfunc() throws Exception {
		urllaunch("https://sl1nk.com/accounts");
//		timeout(10);
//		cookies();
		Thread.sleep(4000);
		Registerdirpom rpom5=new Registerdirpom();
		rpom5.Registerdirfunc();
		timeout(30);
		
//		urllaunch("https://exclusive.zalando.co.uk/exclusive/checkout/address");
//		Checkoutpom cpom5=new Checkoutpom();
//		cpom5.checkoutfunc();
//		timeout(30);
		
		Addresspom apom=new Addresspom();
		apom.address().click();
		apom.addressLine().sendKeys("No:152A,The Cottage main Road,selhurst");
		apom.addtlInfo().sendKeys("opp to Crystal palace");
		apom.postCode().sendKeys("SE25 6PU");
		apom.city().sendKeys("London");
		apom.saveBtn().click();
		apom.phNumber().sendKeys("07400123456");
	}
}
//https://exclusive.zalando.co.uk/exclusive/checkout/address