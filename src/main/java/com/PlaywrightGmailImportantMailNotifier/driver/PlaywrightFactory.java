package com.PlaywrightGmailImportantMailNotifier.driver;

import java.nio.file.Paths;
import java.util.Arrays;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {

	private static Playwright playwright;
	private static BrowserContext context;
	private static BrowserType.LaunchPersistentContextOptions options;
	private static Page page;

	public static Page initBrowser() {

		playwright = Playwright.create();

		options = new BrowserType.LaunchPersistentContextOptions().setChannel("chrome").setHeadless(false)
				.setArgs(Arrays.asList("--disable-blink-features=AutomationControlled"));

		context = playwright.chromium().launchPersistentContext(Paths.get("user-data-dir"), options);

		 page = context.pages().get(0);

		return page;
	}

	public static void closeBrowser() {
		context.clearCookies();
		context.close();
		playwright.close();
	}
}
