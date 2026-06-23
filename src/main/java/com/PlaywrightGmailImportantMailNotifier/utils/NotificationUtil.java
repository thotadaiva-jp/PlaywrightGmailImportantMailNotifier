package com.PlaywrightGmailImportantMailNotifier.utils;

public class NotificationUtil {

    public static void sendNotification(String sender) {

        System.out.println("=================================");
        System.out.println("IMPORTANT EMAIL RECEIVED");
        System.out.println("Sender : " + sender);
        System.out.println("Notification Sent Successfully");
        System.out.println("=================================");
    }
}