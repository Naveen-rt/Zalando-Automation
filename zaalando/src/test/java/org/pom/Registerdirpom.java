package org.pom;

import org.baseclass.Baseclass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registerdirpom extends Baseclass{
	public Registerdirpom() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="username")
	private WebElement emails;
	
	@FindBy(xpath="(//button[@type='submit'])[1]")
	private WebElement continuebtn1;
	
	@FindBy(id="register-password")
	private WebElement password1;
	
	@FindBy(xpath="(//input[@type='text'])[1]")
	private WebElement Firstname1;
	
	@FindBy(xpath="(//input[@type='text'])[2]")
	private WebElement Lastname1;
	
	@FindBy(xpath="(//button[@type='submit'])[5]")
	private WebElement Register2;
	
	public WebElement emails() {
		return emails;
	}
	
	public WebElement continuebtn1() {
		return continuebtn1;
	}
	
	public WebElement password1() {
		return password1;
	}
	
	public WebElement Firstname1() {
		return Firstname1;
	}
	
	public WebElement Lastname1() {
		return Lastname1;
	}
	
	public WebElement Register2() {
		return Register2;
	}
	
	public void Registerdirfunc() throws Exception {
		Registerdirpom rpom5=new Registerdirpom();
		Thread.sleep(1000);
		rpom5.emails().sendKeys("naveenaravind39@gmail.com");
		Thread.sleep(4000);
		rpom5.continuebtn1().click();
		Thread.sleep(8000);
//		timeout(10);
//		rpom5.tab(4);
//		Thread.sleep(2000);
		rpom5.password1().sendKeys("@Aariz2005");
		Thread.sleep(2000);
		rpom5.Firstname1().sendKeys("Aarizu");
		Thread.sleep(2000);
		rpom5.Lastname1().sendKeys("Jubisu");
		Thread.sleep(2000);
		rpom5.Register2().click();
	
	}
}
