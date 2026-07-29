package com.sunbeam.crm.service.impl;

import com.sunbeam.crm.service.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.util.HashMap;
import java.util.Map;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private TemplateEngine templateEngine;

    @Value("${app.mail.from:noreply@crm.com}")
    private String fromEmail;

    @Override
    @Async
    public void sendSimpleEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);

            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send simple email to " + to + ": " + e.getMessage());
        }
    }

    @Override
    @Async
    public void sendHtmlEmail(String to, String subject, String htmlContent) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true);

            mailSender.send(mimeMessage);
        } catch (MessagingException e) {
            System.err.println("Failed to send HTML email to " + to + ": " + e.getMessage());
        }
    }

    @Override
    @Async
    public void sendTemplateEmail(String to, String subject, String templateName, Map<String, Object> templateVariables) {
        try {
            Context context = new Context();
            if (templateVariables != null) {
                context.setVariables(templateVariables);
            }

            // Render Thymeleaf template under /templates/emails/{templateName}.html
            String htmlContent = templateEngine.process("emails/" + templateName, context);
            sendHtmlEmail(to, subject, htmlContent);
        } catch (Exception e) {
            System.err.println("Failed to process Thymeleaf template [" + templateName + "] for " + to + ": " + e.getMessage());
        }
    }

    @Override
    @Async
    public void sendCredentialsEmail(String candidateEmail, String candidateName, String tempPassword, String loginUrl) {
        String subject = "Action Required: Your Application Approved & Account Credentials";

        Map<String, Object> variables = new HashMap<>();
        variables.put("candidateName", candidateName);
        variables.put("candidateEmail", candidateEmail);
        variables.put("tempPassword", tempPassword);
        variables.put("loginUrl", loginUrl != null ? loginUrl : "http://localhost:3000/login");

        sendTemplateEmail(candidateEmail, subject, "credentials-email", variables);
    }
}
