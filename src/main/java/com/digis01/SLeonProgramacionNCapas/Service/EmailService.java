/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.SLeonProgramacionNCapas.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

//    @Autowired
//    private JavaMailSender mailSender;
//
//    public void sendResetEmail(String to, String token) throws MessagingException {
//        String link = "http://localhost:8081/password/reset?token=" + token;
//
//        String htmlContent = "<html>" +
//                "<body style='font-family: Arial, sans-serif;'>" +
//                "<h2>Recuperación de contraseña</h2>" +
//                "<p>Haz clic en el enlace para restablecer tu contraseña:</p>" +
//                "<a href='" + link + "' " +
//                "style='display:inline-block;padding:10px 20px;background:#4CAF50;color:white;text-decoration:none;border-radius:5px;'>" +
//                "Restablecer contraseña</a>" +
//                "<p>Este enlace expirará al usarlo.</p>" +
//                "</body>" +
//                "</html>";
//
//        MimeMessage message = mailSender.createMimeMessage();
//        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
//        helper.setTo(to);
//        helper.setSubject("Restablecer contraseña");
//        helper.setText(htmlContent, true);
//        mailSender.send(message);
//    }
//
//    public void sendConfirmationEmail(String to) throws MessagingException {
//        String htmlContent = """
//            <html>
//            <body style='font-family: Arial, sans-serif;'>
//                <h2>Contraseña actualizada</h2>
//                <p>Tu contraseña fue modificada correctamente.</p>
//            </body>
//            </html>
//        """;
//
//        MimeMessage message = mailSender.createMimeMessage();
//        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
//        helper.setTo(to);
//        helper.setSubject("Contraseña actualizada con éxito");
//        helper.setText(htmlContent, true);
//        mailSender.send(message);
//    }
}





