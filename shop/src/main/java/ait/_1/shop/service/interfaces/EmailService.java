package ait._1.shop.service.interfaces;

import ait._1.shop.model.dto.UserRegistrationDTO;
import ait._1.shop.model.entity.User;

public interface EmailService {
    void sendConfirmationEmail(User user);
}
