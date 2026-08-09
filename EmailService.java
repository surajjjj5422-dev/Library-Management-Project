package com.mycompany.librarymanagementsystem;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

/**
 * Centralized Email Service for RSSM Library System.
 * Sends professional HTML emails via Gmail SMTP for:
 *   - New student account creation
 *   - Book issue confirmation
 *   - Book return confirmation
 *
 * IMPORTANT: Replace SENDER_EMAIL and SENDER_APP_PASSWORD below with your
 * actual Gmail address and 16-character Gmail App Password
 * (https://myaccount.google.com/apppasswords). Do NOT use your normal
 * Gmail login password — it will not work with SMTP.
 */
public class EmailService {

    // ===================== CONFIGURE THESE =====================
    private static final String SENDER_EMAIL = "surajjjj5422@gmail.com";
    private static final String SENDER_APP_PASSWORD = "mugo bgdu blon onkp";
    private static final String SENDER_NAME = "RSSM Library System";
    // ==============================================================

    /**
     * Sends an HTML email in a background thread so the UI never freezes.
     * Errors are silently logged to console — email failure should never
     * block library operations like issuing or returning a book.
     */
    public static void sendEmailAsync(String toEmail, String subject, String htmlBody) {
        if (toEmail == null || toEmail.trim().isEmpty()) {
            System.err.println("EmailService: skipped — recipient email is empty.");
            return;
        }
        Thread emailThread = new Thread(() -> {
            try {
                sendEmail(toEmail, subject, htmlBody);
                System.out.println("EmailService: email sent to " + toEmail);
            } catch (Exception ex) {
                System.err.println("EmailService: failed to send email — " + ex.getMessage());
            }
        });
        emailThread.setDaemon(true);
        emailThread.start();
    }

    /** Synchronous send — used internally by sendEmailAsync. */
    private static void sendEmail(String toEmail, String subject, String htmlBody) throws MessagingException {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SENDER_EMAIL, SENDER_APP_PASSWORD);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(SENDER_EMAIL, SENDER_NAME));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject(subject);
            message.setContent(htmlBody, "text/html; charset=utf-8");
            Transport.send(message);
        } catch (Exception ex) {
            throw new MessagingException("Email send failed: " + ex.getMessage(), ex);
        }
    }

    // ===================== EMAIL TEMPLATES =====================

    /** Shared HTML wrapper — header + footer consistent with app branding. */
    private static String wrapTemplate(String accentColor, String headerTitle, String bodyHtml) {
        return "<html><body style='margin:0;padding:0;background:#eef2f8;font-family:Segoe UI,Arial,sans-serif;'>"
            + "<table width='100%' cellpadding='0' cellspacing='0' style='background:#eef2f8;padding:30px 0;'>"
            + "<tr><td align='center'>"
            + "<table width='520' cellpadding='0' cellspacing='0' style='background:#ffffff;border-radius:10px;overflow:hidden;box-shadow:0 4px 18px rgba(30,60,130,0.15);'>"
            // Header
            + "<tr><td style='background:linear-gradient(135deg,#1e3a82,#3c64c8);padding:22px 28px;'>"
            + "<div style='color:#ffffff;font-size:13px;font-weight:bold;letter-spacing:0.5px;'>RAJASTHAN SWAYATT SHASAN SANSTHA AND MAHAVIDHYALAYA</div>"
            + "<div style='color:#c8e1ff;font-size:11px;margin-top:3px;'>Tonk Road, Jaipur &nbsp;|&nbsp; Library Management System</div>"
            + "</td></tr>"
            // Accent title bar
            + "<tr><td style='background:" + accentColor + ";padding:14px 28px;'>"
            + "<div style='color:#ffffff;font-size:17px;font-weight:bold;'>" + headerTitle + "</div>"
            + "</td></tr>"
            // Body
            + "<tr><td style='padding:26px 28px;'>" + bodyHtml + "</td></tr>"
            // Footer
            + "<tr><td style='background:#f5f7fb;padding:14px 28px;text-align:center;border-top:1px solid #e2e8f5;'>"
            + "<div style='color:#7c8aa8;font-size:11px;'>© 2026 RSSM Library System &nbsp;|&nbsp; All Rights Reserved</div>"
            + "</td></tr>"
            + "</table>"
            + "</td></tr></table>"
            + "</body></html>";
    }

    private static String row(String label, String value) {
        return "<tr>"
            + "<td style='padding:9px 0;color:#64748b;font-size:13px;font-weight:bold;width:150px;border-bottom:1px solid #eef1f7;'>" + label + "</td>"
            + "<td style='padding:9px 0;color:#1e2a4a;font-size:13px;border-bottom:1px solid #eef1f7;'>" + (value != null ? value : "-") + "</td>"
            + "</tr>";
    }

    /** Email sent when a new student account is created. */
    public static void sendAccountCreatedEmail(String toEmail, String studentName, String studentId,
                                                String course, String semester) {
        String body =
            "<p style='color:#334155;font-size:14px;margin:0 0 16px 0;'>Dear <b>" + studentName + "</b>,</p>"
            + "<p style='color:#475569;font-size:13px;margin:0 0 18px 0;'>Your student account has been created successfully. Please keep your Student ID safe — you will need it to log in and access library services.</p>"
            + "<table width='100%' cellpadding='0' cellspacing='0'>"
            + row("Student ID", studentId)
            + row("Name", studentName)
            + row("Course", course)
            + row("Semester", semester)
            + "</table>"
            + "<p style='color:#475569;font-size:12px;margin:20px 0 0 0;font-style:italic;'>Welcome to RSSM Library. Happy reading!</p>";

        String html = wrapTemplate("#1e8a55", "✅ Account Created Successfully", body);
        sendEmailAsync(toEmail, "Welcome to RSSM Library — Your Student ID: " + studentId, html);
    }

    /** Email sent when a book is issued to a student. */
    public static void sendBookIssuedEmail(String toEmail, String studentName, String studentId,
                                            String bookId, String bookName, String writer, String issueDate) {
        String body =
            "<p style='color:#334155;font-size:14px;margin:0 0 16px 0;'>Dear <b>" + studentName + "</b>,</p>"
            + "<p style='color:#475569;font-size:13px;margin:0 0 18px 0;'>The following book has been issued to you. Please return it on time to avoid late fees.</p>"
            + "<table width='100%' cellpadding='0' cellspacing='0'>"
            + row("Student ID", studentId)
            + row("Book ID", bookId)
            + row("Book Name", bookName)
            + row("Writer", writer)
            + row("Issue Date", issueDate)
            + "</table>"
            + "<p style='color:#92650f;font-size:12px;margin:20px 0 0 0;font-style:italic;'>⚠ Please return the book on time to avoid late fees.</p>";

        String html = wrapTemplate("#b3860a", "📚 Book Issued", body);
        sendEmailAsync(toEmail, "Book Issued — " + bookName, html);
    }

    /** Email sent when a book is returned by a student. */
    public static void sendBookReturnedEmail(String toEmail, String studentName, String studentId,
                                              String bookId, String bookName, String returnDate) {
        String body =
            "<p style='color:#334155;font-size:14px;margin:0 0 16px 0;'>Dear <b>" + studentName + "</b>,</p>"
            + "<p style='color:#475569;font-size:13px;margin:0 0 18px 0;'>We have received the following book back from you. Thank you for returning it.</p>"
            + "<table width='100%' cellpadding='0' cellspacing='0'>"
            + row("Student ID", studentId)
            + row("Book ID", bookId)
            + row("Book Name", bookName)
            + row("Return Date", returnDate)
            + "</table>"
            + "<p style='color:#475569;font-size:12px;margin:20px 0 0 0;font-style:italic;'>Thank you for using RSSM Library!</p>";

        String html = wrapTemplate("#0d7fae", "📥 Book Returned", body);
        sendEmailAsync(toEmail, "Book Returned — " + bookName, html);
    }
}