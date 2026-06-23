package com.PlaywrightGmailImportantMailNotifier.stepdefinitions;

import java.util.List;

import com.PlaywrightGmailImportantMailNotifier.hooks.Hooks;
import com.PlaywrightGmailImportantMailNotifier.pages.InboxPage;
import com.PlaywrightGmailImportantMailNotifier.pages.LoginPage;
import com.PlaywrightGmailImportantMailNotifier.services.GmailService;
import com.PlaywrightGmailImportantMailNotifier.utils.NotificationUtil;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GmailNotificationSteps {

    private List<String> inboxEmails;

    @Given("User launches Gmail application")
    public void user_launches_gmail_application() {

    	Hooks.page.navigate("https://mail.google.com");
    	System.out.println("Launching Gmail Application");
    }

    @Given("User logs in with valid credentials")
    public void user_logs_in_with_valid_credentials() {

    	LoginPage loginPage = new LoginPage(Hooks.page);
// give your email and password
        loginPage.login(
                "",
                "");

    	System.out.println("Login Successful");
    }

    @When("User opens Inbox")
    public void user_opens_inbox() {

        InboxPage inboxPage = new InboxPage(Hooks.page);

        inboxPage.verifyInboxLoaded();

        System.out.println("Inbox is opened successfully");
    }

    @When("User reads all unread emails")
    public void user_reads_all_unread_emails() {

        InboxPage inboxPage = new InboxPage(Hooks.page);

        inboxEmails = inboxPage.getUnreadEmailSenders();

        System.out.println("Unread Emails:");
        
        for(String email : inboxEmails) {
            System.out.println(email);
        }
    }
    
    @Then("System should notify only Customer A and Customer B emails")
    public void system_should_notify_only_customer_a_and_customer_b_emails() {

        for(String sender : inboxEmails) {

            if(sender.equalsIgnoreCase("thotadaiva@gmail.com")
                    || sender.equalsIgnoreCase("thota497@gmail.com")) {

                System.out.println("IMPORTANT EMAIL FOUND : " + sender);

                // Call notification utility here
                NotificationUtil.sendNotification(sender);
            }
        }
    }
    

    @Then("System should identify emails from {string}")
    public void system_should_identify_emails_from(String sender) {

        if (inboxEmails.contains(sender)) {
            System.out.println("Important Email Found : " + sender);
        }
    }

    @Then("Notification should be sent for {string}")
    public void notification_should_be_sent_for(String sender) {

        GmailService.sendNotification(sender);
    }

    @Then("System should ignore emails from non-priority senders")
    public void system_should_ignore_emails_from_non_priority_senders() {

        for (String email : inboxEmails) {

            if (!email.equalsIgnoreCase("customerA@gmail.com")
                    && !email.equalsIgnoreCase("customerB@gmail.com")) {

                System.out.println("Ignored Email : " + email);
            }
        }
    }

    @Then("System should verify sender {string}")
    public void system_should_verify_sender(String sender) {

        if (sender.equalsIgnoreCase("customerA@gmail.com")
                || sender.equalsIgnoreCase("customerB@gmail.com")) {

            System.out.println("Important Sender : " + sender);

        } else {

            System.out.println("Non Important Sender : " + sender);
        }
    }

    @Then("Notification should be sent if sender is important")
    public void notification_should_be_sent_if_sender_is_important() {

        System.out.println("Notification Logic Executed");
    }
}
