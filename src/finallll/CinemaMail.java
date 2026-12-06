package finallll;

import java.util.Properties;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

final class CinemaMail {
    private CinemaMail() {
    }

    static MimeMessage newMessage(String recipient) throws MessagingException {
        String sender = System.getenv("CINEMA_SMTP_EMAIL");
        String password = System.getenv("CINEMA_SMTP_APP_PASSWORD");
        if (sender == null || sender.isBlank() || password == null || password.isBlank()) {
            throw new MessagingException("Set CINEMA_SMTP_EMAIL and CINEMA_SMTP_APP_PASSWORD before starting the app.");
        }

        Properties settings = new Properties();
        settings.setProperty("mail.smtp.host", "smtp.gmail.com");
        settings.setProperty("mail.smtp.port", "587");
        settings.setProperty("mail.smtp.auth", "true");
        settings.setProperty("mail.smtp.starttls.required", "true");

        Session session = Session.getInstance(settings, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(sender, password);
            }
        });

        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(sender));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipient));
        return message;
    }
}
