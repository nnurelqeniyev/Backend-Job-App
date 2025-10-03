package az.edu.itbrains.job.services;

import org.springframework.stereotype.Service;


public interface EmailService {

    boolean sendConfirmationEmail(String email, String confirmationToken);
}
