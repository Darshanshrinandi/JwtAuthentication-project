package intern.paravam.EmailSenderTwo.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

@Service
@RequiredArgsConstructor
public class EmailService {


    @Autowired
    private JavaMailSender javaMailSender;

    @Autowired
    private SpringTemplateEngine springTemplateEngine;

    public void sendEmail(String to,String name,String email,String password) throws MessagingException {

        Context context = new Context();
        context.setVariable("name",name);
        context.setVariable("email",email);
        context.setVariable("password",password);

        MimeMessage mailMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mailMessage,true);
        helper.setTo(to);
        helper.setSubject("This email is regarding with your Signup");

        String htmlContent = springTemplateEngine.process("email.html",context);
        helper.setText(htmlContent,true);
        javaMailSender.send(mailMessage);
    }
}
