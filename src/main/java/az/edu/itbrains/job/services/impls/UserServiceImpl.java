package az.edu.itbrains.job.services.impls;

import az.edu.itbrains.job.dtos.auth.RegisterDto;
import az.edu.itbrains.job.models.User;
import az.edu.itbrains.job.repositories.UserRepository;
import az.edu.itbrains.job.services.EmailService;
import az.edu.itbrains.job.services.UserService;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @Override
    public boolean registerUser(RegisterDto registerDto) {

        try {
            User findUser = userRepository.findByEmailIgnoreCase(registerDto.getEmail());
            if (findUser != null){
                return false;
            }
            String token = UUID.randomUUID().toString();
            User user = new User();
            user.setName(registerDto.getName());
            user.setSurname(registerDto.getSurname());
            String password = passwordEncoder.encode(registerDto.getPassword()); // 12345 98a0sf9asd0fad0s9f80a9sdf
            user.setPassword(password);
            user.setEmail(registerDto.getEmail());
            user.setActive(false);
            user.setConfirmationTokenExpirationDate(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10));
            user.setConfirmationTokenExpired(false);
            user.setConfirmationToken(token);
            userRepository.save(user);


            emailService.sendConfirmationEmail(user.getEmail(), token);



            return true;

        }catch (Exception e){
            return false;
        }
    }


    @Override
    public User findUserByEmail(String email) {
        return userRepository.findByEmailIgnoreCase(email);
    }

    @Override
    public boolean confirmAccount(String token, String email) {
        try {
            User findUser = userRepository.findByEmailIgnoreCase(email);
            if (findUser != null  && findUser.getConfirmationToken().equals(token) && !findUser.isConfirmationTokenExpired() && findUser.getConfirmationTokenExpirationDate().after(new Date())){

                findUser.setActive(true);
                findUser.setConfirmationTokenExpired(true);
                userRepository.save(findUser);
                return true;
            }
            return false;
        }catch (Exception e){
            return false;
        }

    }
}