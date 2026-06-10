package my.maven.project.approvazioni.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

@Configuration
public class SmtpConfiguration {
	
    @Value("${smtp-host}")
    String hostSmtp;
    
    @Value("${smtp-port}")
    Integer portSmtp;
    
    @Value("${smtp-username}")
    String usernameSmtp;
    
    @Value("${smtp-password}")
    String passwordSmtp;

    @Bean
    public JavaMailSender getJavaMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost(hostSmtp);
        mailSender.setPort(portSmtp);

        mailSender.setUsername(usernameSmtp);
        mailSender.setPassword(passwordSmtp);

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.ssl.enable", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.auth", "true");
        props.put("mail.debug", "true");

        return mailSender;
    }
}
