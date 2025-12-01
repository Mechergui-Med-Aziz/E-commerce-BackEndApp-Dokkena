package com.example.demo.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;

@Service
public class EmailService {
    
    @Autowired
    private JavaMailSender mailSender;
    @Autowired  
    private UserService userService;
    
    public void sendPasswordResetEmail(String toEmail, User u) {
        String newPassword = generateRandomPassword();
    
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("dokkenacompany@gmail.com");
        message.setTo(toEmail);
        message.setSubject("Réinitialisation de votre mot de passe");
    
        message.setText(
            "Bonjour " + u.getFirstName() + ",\n\n" +
            "Nous avons bien reçu votre demande de réinitialisation de mot de passe.\n" +
            "Voici votre nouveau mot de passe temporaire : " + newPassword + "\n\n" +
            "Pour des raisons de sécurité, nous vous recommandons de le modifier dès votre prochaine connexion.\n\n" +
            "Si vous n'êtes pas à l'origine de cette demande, veuillez contacter notre support technique immédiatement.\n\n" +
            "Cordialement,\n" +
            "L'équipe Dokkena E-Commerce Company\n" +
            "dokkenacompany@gmail.com"
        );
    
        mailSender.send(message);
    
        u.setPassword(newPassword);
        userService.updateUser(u.getId(), u);
    }

    private String generateRandomPassword() {
        int length = 8;
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+-*$#@!";
        Random rand = new Random();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int randomIndex = rand.nextInt(chars.length());
            password.append(chars.charAt(randomIndex));
        }

        return password.toString();
    }

}
