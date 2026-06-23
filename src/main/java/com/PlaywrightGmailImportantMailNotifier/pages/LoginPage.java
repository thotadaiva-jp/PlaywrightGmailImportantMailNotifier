package com.PlaywrightGmailImportantMailNotifier.pages;

import com.microsoft.playwright.Page;

public class LoginPage {

	 private Page page;

	    private String emailTextbox = "input[id='identifierId']";
	    private String nextButton = "#identifierNext";
	    private String passwordTextbox = "input[type='password']";
	    
	    private String passwordNextButton = "//*[@id='passwordNext']/div";
	    public LoginPage(Page page) {
	        this.page = page;
	    }
	    
	    public void login(String email, String password) {

	    	page.locator(emailTextbox).fill(email);
	        page.waitForTimeout(3000);
	        page.locator(nextButton).click();
	        page.waitForTimeout(5000);
	        page.locator(passwordTextbox).fill(password);
	        page.waitForTimeout(5000); // 5 seconds
	        page.locator(passwordNextButton).click();
	        page.waitForTimeout(6000);
	        System.out.println("Login Pass");
	    }
}
