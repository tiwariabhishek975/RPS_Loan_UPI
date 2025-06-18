package com.Leadservices.API.utility;

public class AppConstants {

    // OTP Configuration
    public static final int OTP_EXPIRY_MINUTES = 5;

    // Transaction Statuses
    public static final String TRANSACTION_PENDING_OTP = "PENDING_OTP";
    public static final String TRANSACTION_COMPLETED = "COMPLETED";
    public static final String TRANSACTION_FAILED = "FAILED";

    // Notification Types
    public static final String NOTIFICATION_TYPE_SMS = "SMS";
    public static final String NOTIFICATION_TYPE_EMAIL = "EMAIL";
    public static final String NOTIFICATION_TYPE_PUSH = "PUSH";
}
