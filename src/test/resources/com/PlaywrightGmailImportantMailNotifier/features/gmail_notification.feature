Feature: Gmail Important Email Notification

  Background:
    Given User launches Gmail application
    And User logs in with valid credentials

  Scenario: Notify when Customer A sends an email
    When User opens Inbox
    And User reads all unread emails
    Then System should notify only Customer A and Customer B emails
    And Notification should be sent for "thotadaiva@gmail.com"
