package intern.paravam.EmailSenderTwo.Controller;

import intern.paravam.EmailSenderTwo.Entity.Person;
import intern.paravam.EmailSenderTwo.Service.PersonService;
import intern.paravam.EmailSenderTwo.dto.ApiResponse;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private PersonService personService;


    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Person>> saveUser(@RequestBody Person person) throws MessagingException {
        Person savedPerson = personService.addPerson(person);

        ApiResponse<Person> response= new ApiResponse<Person>(
                HttpStatus.CREATED.value(),
                "User Created SuccessFully",
                savedPerson
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    @PostMapping("/login")
    public String login(@RequestBody Person person){


        return personService.verify(person);
    }


}


