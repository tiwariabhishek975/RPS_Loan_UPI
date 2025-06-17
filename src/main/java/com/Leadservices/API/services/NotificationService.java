package com.Leadservices.API.services;

import com.Leadservices.API.entity.Notification;
import com.Leadservices.API.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

//
//import com.Leadservices.API.dto.EmployeeDto;
//import com.Leadservices.API.entity.Employee;
//import com.Leadservices.API.entity.Partner;
//import com.Leadservices.API.exceptions.ResourceNotFoundException;
//import com.Leadservices.API.exceptions.ValidationException;
//import com.Leadservices.API.repository.EmployeeRepository;
//import com.Leadservices.API.repository.PartnerRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;

    // Existing methods
    public void sendOTP(String mobileNumber, String otp) {
        Notification notification = new Notification();
        notification.setRecipient(mobileNumber);
        notification.setMessage("OTP: " + otp);
        notification.setType("SMS");
        notificationRepository.save(notification);
		        // Integrate with SMS gateway
        System.out.println("OTP sent to " + mobileNumber + ": " + otp);
    }

    public void sendSuccessNotification(String mobileNumber, String transactionId) {
        Notification notification = new Notification();
        notification.setRecipient(mobileNumber);
        notification.setMessage("Transaction " + transactionId + " completed");
        notification.setType("SMS");
        notificationRepository.save(notification);
		// Integrate with notification service
        System.out.println("Transaction " + transactionId + " completed. Notified " + mobileNumber);
    }

    // New methods for controller
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    public List<Notification> getNotificationsByRecipient(String recipient) {
        return notificationRepository.findByRecipient(recipient);
    }

    public List<Notification> getNotificationsByType(String type) {
        return notificationRepository.findByType(type);
    }
}