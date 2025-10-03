package az.edu.itbrains.job.security;

import az.edu.itbrains.job.models.User;
import az.edu.itbrains.job.repositories.UserRepository;
import az.edu.itbrains.job.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService  implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepository.findByEmailIgnoreCase(username);
        if (user != null){
            org.springframework.security.core.userdetails.User loggedUser = new org.springframework.security.core.userdetails.User(
                            user.getEmail(),
                            user.getPassword(),
                            user.isActive(),
                    true,
                    true,
                    true,
                            user.getRoles().stream().map(role -> new SimpleGrantedAuthority(role.getName())).toList()
                    );
            return loggedUser;
        }


        throw new UsernameNotFoundException("User not found");
    }
}
