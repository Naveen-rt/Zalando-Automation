package org.pom;



import java.awt.AWTException;

import org.baseclass.Baseclass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Productfilterpom extends Baseclass{

	public Productfilterpom() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="header-search-input")
	private WebElement searchbar1;
	
	@FindBy(xpath="//div[text()='Sort by']")
	private WebElement sort;
	
	@FindBy(xpath="//span[text()='Newest']")
	private WebElement newest;
	
	@FindBy(xpath="//span[text()='Save']")
	private WebElement savebtn;
	
	@FindBy(xpath="(//span[text()='Size'])[2]")
	private WebElement size;
	
	@FindBy(xpath="//span[text()='8']")
	private WebElement sizes;
	
	@FindBy(xpath="(//span[text()='Save'])[2]")
	private WebElement savebtn1;
	
	public WebElement searchbar1() {
		return searchbar1;
	}
	
//	public WebElement filter() {
//		return filter;
//	}
	
	public WebElement Sort() {
		return sort;
	}
	
	public WebElement newest() {
		return newest;
	}
	
	public WebElement savebtn() {
		return savebtn;
	}
	
	public WebElement size() {
		return size;
	}
	
	public WebElement sizes() {
		return sizes;
	}
	
	public WebElement savebtn1() {
		return savebtn1;
	}
	
	public void Filterfunc() throws AWTException, Exception {
		urllaunch("https://www.zalando.co.uk/");
		cookies();
		Productfilterpom fpom = new Productfilterpom();
		fpom.searchbar1().sendKeys("puma shoes");
		Baseclass.enter();
		timeout(3);
//		fpom.filter().click();
//		timeout(3);
		fpom.Sort().click();
		timeout(3);
		fpom.newest().click();
		timeout(3);
		fpom.savebtn().click();
		timeout(3);
		fpom.size().click();
		timeout(3);
		fpom.sizes().click();
		timeout(3);
		fpom.savebtn1().click();
	}
}

