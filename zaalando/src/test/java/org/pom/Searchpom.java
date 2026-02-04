package org.pom;

import java.awt.AWTException;
import org.baseclass.Baseclass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Searchpom extends Baseclass{
	public Searchpom() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="header-search-input")
	private WebElement searchbar;
	
	public WebElement searchbar() {
		return searchbar;
	}
	public void Searchfunc() throws AWTException, Exception {
	urllaunch("https://www.zalando.co.uk/");
	cookies();
	Searchpom spom = new Searchpom();
	spom.searchbar().sendKeys("Adidas shoes");
	spom.enter();
    }
}
