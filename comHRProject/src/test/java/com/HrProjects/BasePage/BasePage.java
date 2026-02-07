package com.HrProjects.BasePage;

import org.testng.annotations.AfterTest;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.microsoft.playwright.Page;

import utils.Commonutil1;

public class BasePage {
	
	public Page page;
 // @Test
  //public void startingTheBrowser() {
  //}
  @BeforeTest
  public void setup() throws InterruptedException{
	  
	  Commonutil1.readPropertiesFile();
	  
	  Commonutil1.startBrowser(); 
  }
 



  @AfterTest
  public void afterTest() {
  }

}
