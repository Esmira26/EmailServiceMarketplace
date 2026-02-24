package com.example.emailservicemarketplace.controller;

import com.example.emailservicemarketplace.model.ChatMessage;
import com.example.emailservicemarketplace.service.EmailService;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/mail")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmailController {

    private final EmailService emailService;
    private final SimpMessagingTemplate messagingTemplate;

    @GetMapping("/send-email")
    public String sendEmail(@RequestParam String to){
        emailService.sendEmail(to, "Hello", "Order Delivered");
        return "Email sent successfully";
    }

    @PostMapping(value = "/send-attachment", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String sendMailWithFile(@RequestPart("file") MultipartFile file,
                                   @RequestParam("to") String to){
        try {
            emailService.sendEmailWithUploadedFile(
                    to,
                    "Yeni sened geldi",
                    "Istifadeci terefinden yuklenen fayl elavededir.",
                    file);
            return "Email sent successfully";
        }
        catch (MessagingException e) {
            return "Email sent failed" + e.getMessage();
        }
    }

    @PostMapping("/send-notification")
    public void sendNotification(@RequestBody ChatMessage message) {
        // Bu sətir mesajı WebSocket-ə qoşulan bütün frontend-lərə yayır
        messagingTemplate.convertAndSend("/topic/notifications", message);
    }

}
