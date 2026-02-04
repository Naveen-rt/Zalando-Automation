package org.testsuite;
import org.baseclass.Baseclass;
import org.pom.Addresspom;
import org.pom.Addtocartpom;
import org.pom.Checkoutpom;
import org.pom.Homepagepom;
import org.pom.Paymentpom;
import org.pom.Productfilterpom;
import org.pom.Registerpom;
import org.pom.Searchpom;
import org.pom.mousehover;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Testsuite extends Baseclass{
	@BeforeClass
	public void beforeclass() {
		webdriver("chrome");
	}

//	@Test
//	public void handleCookiePopup() throws Exception {
//		Thread.sleep(3000);
//	    // Wait until popup is visible
//	    WebDriverWait wait = new WebDriverWait(driver, 10);
//	    WebElement acceptBtn = wait.until(
//	        ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Accept all']")));
//
//	    // Click to dismiss popup
//	    acceptBtn.click();
//	}
	
//	@Test
//	public void clearCookies() {
//		driver.manage().deleteAllCookies();
//		
//		Set<Cookie> cookies = driver.manage().getCookies();
//		System.out.println("Number of Cookies after Deletion :" + cookies.size());
//		assert cookies.isEmpty();
//	}
	@Test
    public void Homepage() {
		Homepagepom hp1=new Homepagepom();
		hp1.Homepagefunc();
	}
	@Test
	public void Register() throws Exception {
		Registerpom rpom1 = new Registerpom();
		rpom1.Registerfunc();
	}
	
	@Test
	public void search() throws Exception {
		Searchpom spom1 = new Searchpom();
		spom1.Searchfunc();
    }
	
    @Test
    public void productfilter() throws Exception {
    	Searchpom spom2=new Searchpom();
    	spom2.searchbar().sendKeys("puma shoes");
    	Productfilterpom fpom1 = new Productfilterpom();
    	fpom1.Filterfunc();
    }
    
    @Test
    public void mousefunc() throws InterruptedException {
    	mousehover mh = new mousehover();
    	mh.mousehoverfunc();
    }
	
	  @Test
	  public void cartcheck() throws Exception {
		  urllaunch("https://www.zalando.co.uk/");
		  cookies();
		  timeout(30);
		  Addtocartpom ac = new Addtocartpom();
		  ac.testAddToCart();
	  }
	  
	  @Test
	  public void Checkout1() throws Exception {
		  Checkoutpom cpom2=new Checkoutpom();
		  cpom2.checkoutfunc();
	  }
	  
	  @Test
	  public void payment1() throws Exception {
		  Paymentpom ppom1=new Paymentpom();
		  Thread.sleep(1000);
		  ppom1.paymentfunc();
	  }
	
	@Test
	public void Address() throws Exception {
		Addresspom apom1=new Addresspom();
		Thread.sleep(1000);
		apom1.Addressfunc();
	}
	
	  @AfterClass
	    public void tearDown() throws Exception {
		  Thread.sleep(6000);
	        driver.quit();
	    }
}
