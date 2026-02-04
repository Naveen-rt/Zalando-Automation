package org.pom;
import org.baseclass.Baseclass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registerpom extends Baseclass {
	public Registerpom() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="header-user-account-icon")
	private WebElement Register;
	
	@FindBy(name="username")
	private WebElement email;
	
	@FindBy(xpath="//span[text()='Continue']")
	private WebElement continuebtn;
	
	@FindBy(xpath="(//input[@type='password'])[3]")
	private WebElement password;
	
	@FindBy(xpath="//input[@type='text']")
	private WebElement Firstname;
	
	@FindBy(xpath="(//input[@type='text'])[2]")
	private WebElement Lastname;
	
	@FindBy(xpath="(//button[@type='submit'])[5]")
	private WebElement Register1;
	
	@FindBy(xpath="//span[text()='No preference']")
	private WebElement preferences;
	
	@FindBy(xpath="//span[text()='Continue']")
	private WebElement ctbtn;
	
	@FindBy(id="register.newsletter")
	private WebElement discount;
	
	public WebElement Register() {
		return Register;
	}
	
	public WebElement email() {
		return email;
	}
	
	public WebElement continuebtn() {
		return continuebtn;
	}
	
	public WebElement password() {
		return password;
	}
	
	public WebElement Firstname() {
		return Firstname;
	}
	
	public WebElement Lastname() {
		return Lastname;
	}
	
	public WebElement Register1() {
		return Register1;
	}
	
	public WebElement preferences() {
		return preferences;
	}
	
	public WebElement ctbtn() {
		return ctbtn;
	}
	
	public WebElement discount() {
		return discount;
	}
	
	
	public void Registerfunc() throws Exception {
		Registerpom rpom=new Registerpom();
		urllaunch("https://www.zalando.co.uk/");
		cookies();
		timeout(20);
		rpom.Register().click();
		rpom.email().sendKeys("naveenaravind353@gmail.com");
		rpom.continuebtn().click();
		rpom.password().sendKeys("@Aariz2002");
		rpom.Firstname().sendKeys("Naveen");
		rpom.Lastname().sendKeys("Aravind");
		rpom.Register1().click();
		rpom.preferences().click();
		rpom.discount().click();
	    rpom.ctbtn().click();
	    
	}
}
