package ait._1.shop.service;

import ait._1.shop.model.entity.ConfirmationCode;
import ait._1.shop.model.entity.User;
import ait._1.shop.repository.ConfirmCodeRepository;
import ait._1.shop.service.interfaces.ConfirmCodeService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ConfirmCodeServiceImpl implements ConfirmCodeService {

    private final ConfirmCodeRepository repository;

    public ConfirmCodeServiceImpl(ConfirmCodeRepository repository) {
        this.repository = repository;
    }

    @Override
    public String generateConfirmCode(User user) {
        LocalDateTime expired = LocalDateTime.now().plusMinutes(5);
        String value = UUID.randomUUID().toString();
        ConfirmationCode code = new ConfirmationCode(value, expired, user);
        repository.save(code);
        return value;
    }
}

