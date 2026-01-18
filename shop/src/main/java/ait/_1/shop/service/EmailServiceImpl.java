package ait._1.shop.service;

import ait._1.shop.model.entity.User;
import ait._1.shop.service.interfaces.ConfirmCodeService;
import ait._1.shop.service.interfaces.EmailService;
import freemarker.cache.ClassTemplateLoader;
import freemarker.template.Configuration;
import freemarker.template.Template;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;

import java.util.HashMap;
import java.util.Map;

@Service
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender sender;
    private final Configuration mailConfig;
    private final ConfirmCodeService confirmCodeService;

    public EmailServiceImpl(JavaMailSender sender, Configuration mailConfig, ConfirmCodeService confirmCodeService) {
        this.sender = sender;
        this.mailConfig = mailConfig;
        this.confirmCodeService = confirmCodeService;

        mailConfig.setDefaultEncoding("UTF-8");
        mailConfig.setTemplateLoader(new ClassTemplateLoader(EmailServiceImpl.class, "/mail/"));
    }

    @Override
    public void sendConfirmationEmail(User user) {

        MimeMessage message = sender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, "UTF-8");
        String text = generateConfirmationEmail(user);

        try {
            helper.setFrom("alexandra.25101980@gmail.com");
            helper.setTo(user.getEmail());
            helper.setSubject("Registration");
            helper.setText(text, true);

            sender.send(message);
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

    private String generateConfirmationEmail(User user) {
        try {
            Template template = mailConfig.getTemplate("confirm_mail.ftlh");
            String code = confirmCodeService.generateConfirmCode(user);

            Map<String, Object> data = new HashMap<>();
            data.put("name", user.getUsername());
            data.put("link", "http://localhost:9090/register/" + code);

            return FreeMarkerTemplateUtils.processTemplateIntoString(template, data);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
