package org.utsav.web.aoplearning.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.utsav.web.aoplearning.exception.service.MailServiceException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Async
    public void sendSimpleMail(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            mailSender.send(message);
        } catch (MailException e) {
            throw new MailServiceException("Failed to send simple email to " + to);
        }
    }

    @Async
    public void sendHtmlMail(String to, String subject, String htmlBody) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
            helper.setFrom(fromEmail);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlBody, true);
            mailSender.send(mimeMessage);
        } catch (MessagingException | MailException e) {
            throw new MailServiceException("Failed to send HTML email to " + to);
        }
    }

    @Async
    public void sendWelcomeMail(String to, String userName) {
        String subject = "Welcome to HamzaTalkies!";
        String html = """
                <div style="font-family: Arial, sans-serif; padding: 20px;">
                    <h2>Welcome to HamzaTalkies, %s!</h2>
                    <p>Your account is ready. Start exploring curated 4K movies and building your watchlist.</p>
                </div>
                """.formatted(userName);
        sendHtmlMail(to, subject, html);
    }

    @Async
    public void sendLoginMail(String to, String userName) {
        String subject = "Welcome back to HamzaTalkies";
        String loginTime = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));
        String html = buildLoginMailHtml(userName, loginTime);
        sendHtmlMail(to, subject, html);
    }

    private String buildLoginMailHtml(String userName, String loginTime) {
        return """
            <!DOCTYPE html>
            <html lang="en">
            <head>
              <meta charset="UTF-8" />
              <meta name="viewport" content="width=device-width, initial-scale=1.0" />
              <title>Welcome back to HamzaTalkies</title>
            </head>
            <body style="margin:0; padding:0; background-color:#121212; font-family:'Akatab', -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif; color:#eaecef; letter-spacing:0.02em;">
              <table role="presentation" width="100%%" cellspacing="0" cellpadding="0" border="0" style="background-color:#121212; padding:40px 16px;">
                <tr>
                  <td align="center">
                    <table role="presentation" width="100%%" cellspacing="0" cellpadding="0" border="0" style="max-width:560px; background-color:#18191d; border:1px solid #2e3338; border-radius:12px; overflow:hidden;">
                      
                      <!-- Top Accent Bar -->
                      <tr>
                        <td style="height:4px; background-color:#67d5e8; font-size:0; line-height:0;">&nbsp;</td>
                      </tr>

                      <!-- Brand Header -->
                      <tr>
                        <td align="center" style="padding:32px 32px 16px 32px;">
                          <div style="display:inline-block; padding:6px 14px; border-radius:999px; background-color:#1f353b; border:1px solid #2e4f58; color:#67d5e8; font-size:11px; font-weight:600; letter-spacing:0.14em; text-transform:uppercase;">
                            Curated Cinema · 4K Studio
                          </div>
                          <h1 style="margin:18px 0 0 0; font-family:'Alice', Georgia, serif; font-size:28px; font-weight:600; color:#eaecef; letter-spacing:-0.01em;">
                            Hamza<span style="color:#67d5e8;">Talkies</span>
                          </h1>
                        </td>
                      </tr>

                      <!-- Main Content -->
                      <tr>
                        <td style="padding:12px 32px 28px 32px; text-align:center;">
                          <h2 style="margin:0 0 12px 0; font-family:'Alice', Georgia, serif; font-size:22px; font-weight:500; color:#ffffff;">
                            Welcome back, %s!
                          </h2>
                          <p style="margin:0 0 24px 0; font-size:15px; line-height:1.65; color:#9aa4ad;">
                            You have successfully signed in to your HamzaTalkies account. Your curated watchlist, ratings, and 4K streams are ready whenever you are.
                          </p>

                          <!-- Login Details Box -->
                          <table role="presentation" width="100%%" cellspacing="0" cellpadding="0" border="0" style="background-color:#121316; border:1px solid #2a2f35; border-radius:8px; margin-bottom:28px;">
                            <tr>
                              <td style="padding:14px 18px; text-align:left; font-size:12px; color:#8f9aa3; font-family:Menlo, Consolas, monospace;">
                                <div style="margin-bottom:6px;">
                                  <span style="color:#67d5e8;">STATUS:</span> Signed in successfully
                                </div>
                                <div>
                                  <span style="color:#67d5e8;">TIME:</span> %s
                                </div>
                              </td>
                            </tr>
                          </table>

                          <!-- CTA Button -->
                          <a href="http://localhost:3000/movies"
                             style="display:inline-block; background-color:#67d5e8; color:#000000; text-decoration:none; font-size:14px; font-weight:700; padding:12px 28px; border-radius:999px; letter-spacing:0.02em;">
                            Explore Movies &rarr;
                          </a>
                        </td>
                      </tr>

                      <!-- Divider -->
                      <tr>
                        <td style="padding:0 32px;">
                          <div style="height:1px; background-color:#2a2f35;"></div>
                        </td>
                      </tr>

                      <!-- Footer -->
                      <tr>
                        <td style="padding:20px 32px 28px 32px; text-align:center; font-size:12px; line-height:1.6; color:#77818a;">
                          <p style="margin:0 0 6px 0;">
                            If this wasn&apos;t you, please reset your password immediately.
                          </p>
                          <p style="margin:0; font-family:Menlo, Consolas, monospace; font-size:11px; color:#5c656d;">
                            &copy; 2026 HAMZATALKIES · ALL RIGHTS RESERVED
                          </p>
                        </td>
                      </tr>

                    </table>
                  </td>
                </tr>
              </table>
            </body>
            </html>
            """.formatted(userName, loginTime);
    }
}