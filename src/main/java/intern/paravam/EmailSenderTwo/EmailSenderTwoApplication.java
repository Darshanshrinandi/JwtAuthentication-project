package intern.paravam.EmailSenderTwo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class EmailSenderTwoApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmailSenderTwoApplication.class, args);
	}

}
