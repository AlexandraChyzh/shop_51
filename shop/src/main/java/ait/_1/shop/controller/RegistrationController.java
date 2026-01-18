package ait._1.shop.controller;

import ait._1.shop.model.dto.UserRegistrationDTO;
import ait._1.shop.security.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/register")
public class RegistrationController {

    private final UserService service;

    public RegistrationController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public String register(@RequestBody UserRegistrationDTO registrationDTO) {
        service.register(registrationDTO);
        return "Registration complete. Please check your email.";
    }
}
