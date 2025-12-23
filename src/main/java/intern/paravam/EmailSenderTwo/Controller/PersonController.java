package intern.paravam.EmailSenderTwo.Controller;

import intern.paravam.EmailSenderTwo.Entity.Person;
import intern.paravam.EmailSenderTwo.Service.PersonService;
import intern.paravam.EmailSenderTwo.dto.ApiResponse;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {
    @Autowired
    private PersonService personService;

    @GetMapping("/allUsers")
    public ResponseEntity<ApiResponse<List<Person>>> findAll() {
        List<Person> allPersons = personService.findAllPersons();

        ApiResponse<List<Person>> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Users fetched successfully",
                allPersons
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }



    @PutMapping("/update/id/{id}")
    public ResponseEntity<ApiResponse<Person>> updateUser(@PathVariable Long id, @RequestBody Person person) throws MessagingException {
        personService.updatePerson(id,person);

        ApiResponse<Person> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "User Updated Successfully",
                person
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ApiResponse<Person>> findById(@PathVariable Long id){
        Person person = personService.findPersonById(id);

        ApiResponse<Person> response = new ApiResponse<>(
              HttpStatus.OK.value(),
              "User Fecthed Succesfully",
              person
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<Person> deleteById(@PathVariable Long id){

        personService.deletePerson(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/deleteAll")
    public ResponseEntity<Person> deleteAllPersons(){
        personService.deleteAllUsers();

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
