package com.PlaywrightGmailImportantMailNotifier.hooks;

import com.PlaywrightGmailImportantMailNotifier.driver.PlaywrightFactory;
import com.microsoft.playwright.Page;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    public static Page page;

    @Before
    public void setup() {

        System.out.println("===== HOOK BEFORE EXECUTED =====");

        page = PlaywrightFactory.initBrowser();

        System.out.println("Page Object: " + page);
    }

    @After
    public void tearDown() {

        PlaywrightFactory.closeBrowser();
    }
}
