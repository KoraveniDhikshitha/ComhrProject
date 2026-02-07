package com.HrProjects.tests;

import org.testng.annotations.Test;

import com.HrProjects.BasePage.BasePage;

import Pages.LoginPage;
import Pages.PIMPage;
import utils.Commonutil1;
import utils.TestNGUtils;

public class TestPIMPage extends BasePage {
	
	static LoginPage LoginPage = new LoginPage();
	
	PIMPage pimpage = new PIMPage();
@Test(description="verify wether the employee is added or not")
	public static void addEmployeeThenVerify() {
	
	LoginPage.login();
	
	//validate welcome message
	TestNGUtils.assertTrue(Commonutil1.getElementText(LoginPage.welcomePage()),"Welcome selenium");
	
	System.out.println("login successful");

	}

}
