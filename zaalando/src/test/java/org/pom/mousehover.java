package org.pom;

import org.baseclass.Baseclass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class mousehover extends Baseclass{
	public mousehover() {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="header-user-account-icon")
	private WebElement icon;

    
    public WebElement icon() {
    	return icon;
    }
    
    
    public void mousehoverfunc() throws InterruptedException {
    	urllaunch("https://www.zalando.co.uk/");
    	Thread.sleep(2000);
    	timeout(20);
    	a.moveToElement(icon).perform();
	}
    
    
    
    
    
}