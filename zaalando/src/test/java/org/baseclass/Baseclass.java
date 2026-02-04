package org.baseclass;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Baseclass {
	public static WebDriver driver;
	public static Robot r;
	public static Actions a;
	public static Alert al;
	public static JavascriptExecutor js;
	public static void webdriver(String browser) {
		if(browser.equals("chrome")) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
	    }
		else if(browser.equals("edge")){
		WebDriverManager.edgedriver().setup();	
		driver = new EdgeDriver();
		}
		else {
			System.err.println("You enter the wrong browser");
		}
	}
	public static void urllaunch(String url) {
		driver.get(url);
		driver.manage().window().maximize();
	}
	public static void timeout(int sec) {
		driver.manage().timeouts().implicitlyWait(sec,TimeUnit.SECONDS);
	}
//	public static void duration(int sec) {
//		try {
//			WebDriverWait wait = new WebDriverWait(driver, 10);
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	}
	public static void  send(WebElement wb,String valu) {
		wb.sendKeys(valu);
	}

	public static File screenshot(String loc) throws IOException {
		TakesScreenshot tk=(TakesScreenshot)driver;
		File src=tk.getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\venka\\OneDrive\\Documents\\Venkateswaran ANUDIP\\org.maven.auto\\src\\test\\resources\\screenshot"+loc+".png"); 
		FileUtils.copyFile(src, dest);
		return dest;
	}
	public static void exit() {
	driver.quit();  
	}
	public static void cookies() throws Exception {
		Thread.sleep(4000);
        { 
        int times = 6;	
        for(int i=0; i<times; i++) {
        	tab(0);
    	}
        Thread.sleep(2000);
            enter();
        
        }
	}
	public static void enter() throws AWTException {
	    r=new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}
	public static void tab(int value) throws AWTException {
		r=new Robot();
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
	}
	public static void draganddrop() {
		 a=new Actions(driver);
		a.dragAndDrop(null, null);
	}
	public static void moveTOElement() {
		a=new Actions(driver);
		a.moveToElement(null).perform();
	}
	public static void down() {
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
	}
	public static void up() {
		r.keyPress(KeyEvent.VK_UP);
		r.keyRelease(KeyEvent.VK_UP);
	}
	public static void left() {
		r.keyPress(KeyEvent.VK_LEFT);
		r.keyRelease(KeyEvent.VK_LEFT);
	}
	public static void right() {
		r.keyPress(KeyEvent.VK_RIGHT);
		r.keyRelease(KeyEvent.VK_RIGHT);
	}
	public static void aldismiss() {
	al=driver.switchTo().alert();
	al.dismiss();
	}
	public static void alaccept() {
		al=driver.switchTo().alert();
		al.accept();
		}
	public static void algettext() {
		al=driver.switchTo().alert();
		al.getText();
		}
	public static void alsendkeys(String sendval) {
		al=driver.switchTo().alert();
		al.sendKeys(sendval);
		}
	public static void back() {
		driver.navigate().back();
	}
	public static void forward() {
		driver.navigate().forward();
	}
	public static void refresh() {
		driver.navigate().refresh();
	}
	public static void windowhandle() {
		driver.getWindowHandle();
	}
	public static void doubleclick(WebElement element) {
		a.doubleClick(element);
	}
	public static void scroll() {
		 js = (JavascriptExecutor) driver;
		 js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	}
}
	