package com.kiran.supportagent;

import java.util.Locale;

public class SupportAgent {
    public String reply(String message) {
        String text = message == null ? "" : message.toLowerCase(Locale.ROOT);
        if (text.contains("refund")) return "Refunds are processed to the original payment method after approval.";
        if (text.contains("delivery") || text.contains("order")) return "Please share your order ID so I can check the delivery status.";
        if (text.contains("complaint")) return "I can create a support ticket. Please describe the issue.";
        if (text.contains("human")) return "I will escalate this conversation to a human support executive.";
        return "I can help with orders, delivery, refunds, product questions, and complaints.";
    }
}
