package ait._1.shop.security;

import ait._1.shop.model.dto.UserRegistrationDTO;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {

    void register(UserRegistrationDTO registrationDTO);
}
