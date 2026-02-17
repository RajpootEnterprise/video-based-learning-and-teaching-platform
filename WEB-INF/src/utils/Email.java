package utils;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import models.User;

public class Email {
    private User user;
    private String recipient;
    private String subject;
    private String body;

    public Email(User user) {
        this.user = user;
        this.recipient = user.getEmail();
    }

    public Email(String recipient) {
        this.recipient = recipient;
    }

    public void createEmail() {
        String companyName = "Rajpoot and Sons Pvt Ltd";
        String companyLogoUrl = "https://example.com/logo.png"; // Replace with the actual logo URL
        String verificationLink = "https://example.com/verify"; // Replace with the actual verification link
    
        if (user != null) {
            this.subject = "Welcome to " + companyName + "!";
            this.body = String.format(
                "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "    <style>" +
                "        body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }" +
                "        .email-container { max-width: 600px; margin: 0 auto; border: 1px solid #ddd; padding: 20px; border-radius: 10px; background-color: #f9f9f9; }" +
                "        .header { text-align: center; margin-bottom: 20px; }" +
                "        .footer { margin-top: 20px; font-size: 12px; text-align: center; color: #777; }" +
                "        .verify-button { display: inline-block; background-color: #4CAF50; color: white; text-decoration: none; padding: 10px 20px; border-radius: 5px; margin-top: 20px; }" +
                "        .verify-button:hover { background-color: #45a049; }" +
                "    </style>" +
                "</head>" +
                "<body>" +
                "    <div class='email-container'>" +
                "        <div class='header'>" +
                "            <img src='%s' alt='%s Logo' width='150'>" +
                "            <h1>Welcome to %s!</h1>" +
                "        </div>" +
                "        <p>Hello %s,</p>" +
                "        <p>Thank you for joining <strong>%s</strong>. We are thrilled to have you on board!</p>" +
                "        <p>Please click the button below to verify your email address:</p>" +
                "        <a href='%s' class='verify-button'>Verify Email</a>" +
                "        <p>If the button above doesn't work, you can also copy and paste the following link into your browser:</p>" +
                "        <p><a href='%s'>%s</a></p>" +
                "        <p>Best Regards,<br>The %s Team</p>" +
                "        <div class='footer'>" +
                "            <p>&copy; %d %s. All Rights Reserved.</p>" +
                "        </div>" +
                "    </div>" +
                "</body>" +
                "</html>",
                companyLogoUrl, companyName, companyName,
                user.getName(), companyName,
                verificationLink, verificationLink, verificationLink,
                companyName,
                java.util.Calendar.getInstance().get(java.util.Calendar.YEAR), companyName
            );
        } else {
            this.subject = "Notification from " + companyName;
            this.body = String.format(
                "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "    <style>" +
                "        body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }" +
                "        .email-container { max-width: 600px; margin: 0 auto; border: 1px solid #ddd; padding: 20px; border-radius: 10px; background-color: #f9f9f9; }" +
                "        .header { text-align: center; margin-bottom: 20px; }" +
                "        .footer { margin-top: 20px; font-size: 12px; text-align: center; color: #777; }" +
                "    </style>" +
                "</head>" +
                "<body>" +
                "    <div class='email-container'>" +
                "        <div class='header'>" +
                "            <img src='%s' alt='%s Logo' width='150'>" +
                "            <h1>%s Notification</h1>" +
                "        </div>" +
                "        <p>Hello,</p>" +
                "        <p>This is a generic notification from <strong>%s</strong>.</p>" +
                "        <p>Thank you for your attention.</p>" +
                "        <div class='footer'>" +
                "            <p>&copy; %d %s. All Rights Reserved.</p>" +
                "        </div>" +
                "    </div>" +
                "</body>" +
                "</html>",
                companyLogoUrl, companyName, companyName,
                companyName,
                java.util.Calendar.getInstance().get(java.util.Calendar.YEAR), companyName
            );
        }
    }
    

    public boolean send() {
        boolean flag = false;

        final String senderEmail = "siddhantsinghrajpoot91@gmail.com";
        final String senderPassword = "qazsrcylrgiugwjg";

        Properties properties = new Properties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");

        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, senderPassword);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(senderEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipient));
            message.setSubject(subject);
            message.setText(body);
            message.setContent(body, "text/html; charset=utf-8");

            Transport.send(message);
            flag = true;
        } catch (MessagingException e) {
            e.printStackTrace();
        }
        

        return flag;
    }
}
