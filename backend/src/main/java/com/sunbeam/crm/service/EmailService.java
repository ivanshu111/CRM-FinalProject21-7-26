package com.sunbeam.crm.service;

import java.util.Map;

public interface EmailService {
    
    /**
     * Send a plain text email asynchronously.
     */
    void sendSimpleEmail(String to, String subject, String body);

    /**
     * Send a raw HTML content email asynchronously.
     */
    void sendHtmlEmail(String to, String subject, String htmlContent);

    /**
     * Render a Thymeleaf HTML template with variables and send it asynchronously.
     * 
     * @param to Recipient email address
     * @param subject Email subject line
     * @param templateName Thymeleaf template name under /templates/emails/ (e.g. "credentials-email")
     * @param templateVariables Key-value pairs for Thymeleaf context variables
     */
    void sendTemplateEmail(String to, String subject, String templateName, Map<String, Object> templateVariables);

    /**
     * Send candidate onboarding email containing temporary credentials rendered via Thymeleaf template.
     */
    void sendCredentialsEmail(String candidateEmail, String candidateName, String tempPassword, String loginUrl);
}
