package com.tests;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class NewTest2 {
	Page driver;
	Browser  browser;
	  Playwright playwright;
  @Test
  public void verifyTheWebPage() throws InterruptedException {
	//navigate the app url
	  driver.navigate("https://admin-demo.nopcommerce.com/admin/");
	  //get the title of webpage

   String Title= driver.title();
   System.out.println("title of webpage : "+Title);
   //-------------------------------------verification code
	  Assert.assertEquals(Title, "nopCommerce demo store. Login");
	  //identifying username and enter username
	  driver.locator("[id='Email']").fill("admin@yourstore.com");
      
      driver.locator("[id='Password']").fill("admin");
      
      driver.locator("[class='button-1 login-button']").click();
   
   
  }
  @BeforeClass
  public void openBrowser() {
	  //start the playwright engine
	 playwright =  Playwright.create(); 
      //launch the browser

      browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
      //open the new tab  from  the browser
      driver =  browser.newPage();
      
  }

  @AfterClass
  public void closeBrowser() {
  }

}
