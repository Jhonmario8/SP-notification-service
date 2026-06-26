package com.sp.notificationservice;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/notifications")
public class EmailController {

    private final EmailService emailService;

    @PostMapping("/reservation-created")
    public void sendEmail(@RequestBody String to){
        emailService.sendEmail(
               to,
                NotificationConstants.RESERVATION_CREATED_SUBJECT,
                NotificationConstants.RESERVATION_CREATED_TEXT
        );
    }

    @PostMapping("/reservation-canceled")
    public void sendEmailCanceled(@RequestBody String to){
        emailService.sendEmail(
                to,
                NotificationConstants.RESERVATION_CANCELED_SUBJECT,
                NotificationConstants.RESERVATION_CANCELED_TEXT

        );
    }

}
