package my.maven.project.service;

import java.util.List;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

/*
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-mail</artifactId>
        </dependency>
        
	smtp-host: authsmtp.securemail.pro
	smtp-port: 465
	smtp-username: mdm@linearlab.it
	smtp-password: mdmlinearlab  
	smtp-reply-from: noreply@linearsystem.it

*/        

@Component
public class EmailService {
	
    @Value("${smtp-reply-from}")
    private String smtpReplyFrom;

    @Autowired
    private JavaMailSender emailSender;

    public void sendSimpleMessage(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(smtpReplyFrom);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        emailSender.send(message);
    }

    public void sendToMultiple(List<String> toArr, String subject, String text) throws MessagingException {
    
    //        text = "<html> " + text + " </html>";
//        text = text.replace("\\n"," <br>");
//        text = text.replace("\"","");
//        text = text.replace("\\","");
//        text = text.replace(" ", "&nbsp;");

//        String text = "<html> In allegato e' disponibile il report in oggetto. <br>" +
//                "Cordiali saluti. </html>";

        MimeMessage message = emailSender.createMimeMessage();

        message.setSubject(subject);
        MimeMessageHelper helper;
        helper = new MimeMessageHelper(message, true);
        helper.setFrom(smtpReplyFrom);
        String[] to = toArr.toArray(new String[0]);
        helper.setTo(to);
        helper.setText(text, true);
        emailSender.send(message);
        
    }
    
}
