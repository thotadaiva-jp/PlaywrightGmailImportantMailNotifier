package com.PlaywrightGmailImportantMailNotifier.pages;

import java.util.ArrayList;
import java.util.List;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class InboxPage {

    private Page page;

    public InboxPage(Page page) {
        this.page = page;
    }

    public void verifyInboxLoaded() {

        page.waitForLoadState();

        // Verify Gmail inbox is loaded
        page.waitForSelector("div[role='button'][gh='cm']");

        System.out.println("Inbox loaded successfully");
    }

    public List<String> getUnreadEmailSenders() {

        List<String> senders = new ArrayList<>();

        page.waitForLoadState();

        // Gmail unread emails
        Locator unreadRows = page.locator("//tr[contains(@class,'zE')]");

        int count = unreadRows.count();

        System.out.println("Unread Email Count : " + count);

        for (int i = 0; i < count; i++) {

            try {

                Locator senderLocator =
                        unreadRows.nth(i)
                                  .locator("span.zF[email]")
                                  .first();

                String sender = senderLocator.getAttribute("email");

                if (sender != null && !sender.isEmpty()) {

                    System.out.println("Sender : " + sender);

                    senders.add(sender);
                }

            } catch (Exception e) {

                System.out.println(
                        "Unable to read sender for row : " + i);
            }
        }

        return senders;
    }
}
