package com.PlaywrightGmailImportantMailNotifier.services;

import com.slack.api.Slack;
import com.slack.api.webhook.Payload;
import com.slack.api.webhook.WebhookResponse;

public class SlackNotificationService {
	
    private static final String WEBHOOK_URL = "";

    public static void sendNotification(String message) {

        try {
            Slack slack = Slack.getInstance();

            Payload payload = Payload.builder()
                    .text(message)
                    .build();

            WebhookResponse response =
                    slack.send(WEBHOOK_URL, payload);

            System.out.println("Status Code: " + response.getCode());
            System.out.println("Response: " + response.getBody());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
