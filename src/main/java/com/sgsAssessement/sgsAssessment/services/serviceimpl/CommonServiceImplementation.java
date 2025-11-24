package com.sgsAssessement.sgsAssessment.services.serviceimpl;

import com.sgsAssessement.sgsAssessment.enums.HttpStatusEnum;
import com.sgsAssessement.sgsAssessment.exception.CustomeException;
import com.sgsAssessement.sgsAssessment.services.CommonService;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.NoSuchMessageException;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.io.IOException;
import java.io.StringWriter;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class CommonServiceImplementation implements CommonService {

    @Autowired
    private MessageSource messageSource;

    @Autowired
    private Environment env;

    @Autowired
    private JavaMailSender mailSender;



    @Override
    public boolean passwordMatchesConfirmation(String password, String confirmPassword) {
        return password.equals(confirmPassword);
    }

    @Override
    public String sendingEmailForForgotPassword(String emailTo, String firstName, String pin) throws IOException {
        String senderEmail = "noreply@zionportal.co.za"; // Updated from your Gmail

        try {
            // Create the MIME message using Spring's mailSender
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(senderEmail);
            helper.setTo(emailTo);
            helper.setSubject("Verification Code");

            // Load and process the Freemarker template
            Configuration config = new Configuration(Configuration.DEFAULT_INCOMPATIBLE_IMPROVEMENTS);
            config.setClassForTemplateLoading(this.getClass(), "/templates");
            Template template = config.getTemplate("email-template-forgot-password.ftl");

            Map<String, Object> model = new HashMap<>();
            model.put("firstName", firstName);
            model.put("pin", pin);

            StringWriter writer = new StringWriter();
            template.process(model, writer);
            String htmlContent = writer.toString();

            helper.setText(htmlContent, true); // true = HTML content

            // Send the email
            mailSender.send(message);
            System.out.println("Forgot password email sent successfully!");

        } catch (MessagingException | TemplateException e) {
            e.printStackTrace();
        }

        return senderEmail;
    }

    @Override
    public boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        Pattern pattern = Pattern.compile(emailRegex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }


    @Override
    public String getMessage(String key, Object... args) {
        Locale locale = LocaleContextHolder.getLocale();
        String respMessage = null;
        try {
            respMessage = messageSource.getMessage(key, args, locale);
        } catch (NoSuchMessageException e) {
            respMessage = new MessageFormat(env.getProperty(key)).format(args);
        }
        return respMessage;
    }

    @Override
    public void isValidPassword(String password) {
        StringBuilder errorMessage = new StringBuilder("The password is incorrect. It must contain:");

        boolean hasLowerCase = password.matches(".*[a-z].*");
        boolean hasUpperCase = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasMinLength = password.length() >= 8;

        if (!hasLowerCase) {
            throw new CustomeException().setDeveloperMessage(HttpStatusEnum.SECOND_NAME_ERROR.getDeveloperMessage())
                    .setResponseCode(500)
                    .setResponseMessage("\n- Password at least one lowercase letter (abcdef..).")
                    .setStatusCode(HttpStatus.NOT_FOUND);
        }
        if (!hasUpperCase) {
            throw new CustomeException().setDeveloperMessage(HttpStatusEnum.SECOND_NAME_ERROR.getDeveloperMessage())
                    .setResponseCode(500)
                    .setResponseMessage("\n- Password at least one uppercase letter (ABCDEF...).")
                    .setStatusCode(HttpStatus.NOT_FOUND);
        }
        if (!hasDigit) {
            throw new CustomeException().setDeveloperMessage(HttpStatusEnum.SECOND_NAME_ERROR.getDeveloperMessage())
                    .setResponseCode(500)
                    .setResponseMessage("\n- Password at least one digit (0,1,2,4,5,6,7,8,9).")
                    .setStatusCode(HttpStatus.NOT_FOUND);
        }
        if (!hasMinLength) {
            throw new CustomeException().setDeveloperMessage(HttpStatusEnum.SECOND_NAME_ERROR.getDeveloperMessage())
                    .setResponseCode(500)
                    .setResponseMessage("\n- Password Minimum length of 8 characters.")
                    .setStatusCode(HttpStatus.NOT_FOUND);
        }



    }


}
