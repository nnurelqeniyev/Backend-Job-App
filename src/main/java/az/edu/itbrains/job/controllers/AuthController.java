package az.edu.itbrains.job.controllers;


import az.edu.itbrains.job.dtos.auth.RegisterDto;
import az.edu.itbrains.job.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @GetMapping("/login")
    public String login(){
        return "auth/login.html";
    }

    @GetMapping("/register")
    public String register(Model model){
        model.addAttribute("registerDto", new RegisterDto());
        return "auth/register.html";
    }


    @PostMapping("/register")
    public String register(@Valid RegisterDto registerDto,BindingResult bindingResult, Model model ){

        if (bindingResult.hasErrors()) {
            model.addAttribute("registerDto", registerDto);
            return "auth/register.html";
        }
        boolean result = userService.registerUser(registerDto);
        return "redirect:/login";
    }

    @GetMapping("/confirm")
    public String confirm(String token, String email){
        String test = "asdf";
        boolean result = userService.confirmAccount(token, email);
        return "auth/confirm.html";
    }
}