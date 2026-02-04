package org.pom;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.baseclass.Baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Homepagepom extends Baseclass {
	public Homepagepom() {
		PageFactory.initElements(driver, this);
	}
	public void Homepagefunc() {
		urllaunch("https://www.zalando.co.uk/");
		
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Zalando"), "Title doesn't contain Zalando");

        WebElement logo = driver.findElement(By.cssSelector("//span[@data-testid='logo-main']"));
        Assert.assertTrue(logo.isDisplayed(), "Zalando logo is not displayed");
	}
}