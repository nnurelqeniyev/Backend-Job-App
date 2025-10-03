package az.edu.itbrains.job.services.impls;

import az.edu.itbrains.job.services.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {
    @Autowired
    private JavaMailSender emailSender;



    @Override
    public boolean sendConfirmationEmail(String email, String confirmationToken) {
        try{
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("blanche38@ethereal.email");
            message.setTo("blanche38@ethereal.email");
            message.setSubject("Confirmation Email");
            String confirmationUrl = "http://localhost:8080/confirm?token=" + confirmationToken+"&email="+email;
            message.setText(confirmationUrl);
            emailSender.send(message);
            return true;
        }catch (Exception e){
            System.out.println(e.getMessage());
            return false;
        }
    }
}
