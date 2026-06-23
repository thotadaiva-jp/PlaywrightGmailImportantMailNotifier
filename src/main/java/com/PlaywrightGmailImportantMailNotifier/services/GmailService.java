package com.PlaywrightGmailImportantMailNotifier.services;

public class GmailService {

	public static void sendNotification(String sender) {
        String message =
                "📧 Important Gmail Alert\n" +
                "Sender: " + sender + "\n" +
                "Time: " + java.time.LocalDateTime.now();

        SlackNotificationService.sendNotification(message);
	}
}
