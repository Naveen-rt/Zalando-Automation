package org.pom;

import java.awt.event.KeyEvent;

import org.baseclass.Baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

	public class Addtocartpom extends Baseclass{

		public Addtocartpom() {
			PageFactory.initElements(driver,this);
		}
		
	    @Test
	    public void testAddToCart() throws Exception {
	        // Step 1: Navigate to product page
	        WebElement product = driver.findElement(By.xpath("//span[text()='Shoes']"));
	        product.click();
	   
//	        Thread.sleep(7000);
//	        { 
//	        int times = 6;	
//	        for(int i=0; i<times; i++) {
//	        	tab();
//	    	}
//	        Thread.sleep(2000);
//	            enter();
//	        
//	        }
	        Thread.sleep(3000);
	        
	        WebElement productclk = driver.findElement(By.xpath("//span[text()='CAMPUS 00S - Trainers - core black/footwear white/off-white' or text()='MAYZE CLASSIC - Trainers - white']"));
	        productclk.click();
	        
	        Thread.sleep(2000);
	        
	        WebElement size = driver.findElement(By.id("label-element"));
	        size.click();
	        
	        WebElement size1=driver.findElement(By.xpath("//span[text()='7']"));
	        size1.click();

	        WebElement cart = driver.findElement(By.xpath("//span[text()='Add to bag']"));
	        cart.click();
	        Thread.sleep(2000);
	        
//	        WebElement size = driver.findElement(By.xpath("//label[@for='size-picker-PU111A0OH-A110007000']"));
//	        size.click();

	        Thread.sleep(2000);
	        
	        WebElement cartpage = driver.findElement(By.xpath("//span[text()='1']"));
	        cartpage.click();
	        	        
	        Thread.sleep(2000);

	        WebElement cartItem = driver.findElement(By.xpath("//div[@class='x7LsVH AcNrW- yA9P2b']"));
	        String productName = cartItem.findElement(By.xpath("//span[text()='MAYZE CLASSIC - Trainers - white' or text()='CAMPUS 00S - Trainers - core black/footwear white/off-white'] ")).getText();
	        
            Assert.assertEquals(productName, "CAMPUS 00S - Trainers - core black/footwear white/off-white", "Product not found in cart!");
	        
	        String Alldetails =  driver.findElement(By.xpath("//div[@class='x7LsVH AcNrW- yA9P2b']")).getText();
	        
	        System.out.println(Alldetails);
		}	
	}

