package intern.paravam.EmailSenderTwo.Service;

import intern.paravam.EmailSenderTwo.Entity.Person;
import intern.paravam.EmailSenderTwo.JwtConfig.JwtService;
import intern.paravam.EmailSenderTwo.Repository.PersonRepo;
import jakarta.mail.MessagingException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonService {

    @Autowired
    private PersonRepo personRepo;


    @Autowired
    private EmailService emailService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService  jwtService;




    public List<Person>  findAllPersons(){
        return personRepo.findAll();
    }

    public Person findPersonById(Long id){
        return personRepo.findById(id).get();
    }

    @Transactional
    public Person addPerson(Person person) throws MessagingException {
        person.setPassword(passwordEncoder.encode(person.getPassword()));
        Person savedPerson = personRepo.save(person);

      emailService.sendEmail(  savedPerson.getEmail(),
              savedPerson.getName(),
              savedPerson.getEmail(),
              savedPerson.getPassword());


        return savedPerson;
    }

    public void deletePerson(Long id){
        Person person =  personRepo.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
        personRepo.delete(person);
    }
    public void deleteAllUsers(){
        personRepo.deleteAll();;
    }

    public Person updatePerson(Long id , Person person){
        Person newPerson = personRepo.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
        newPerson.setName(person.getName());
        newPerson.setPassword(passwordEncoder.encode(person.getPassword()));
        newPerson.setEmail(person.getEmail());

        return personRepo.save(newPerson);
    }

    public String verify(Person person) {

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(person.getEmail(),person.getPassword()));
        if(authentication.isAuthenticated()) {
            return jwtService.generateToken(person.getEmail());
        }
        else {
            throw  new RuntimeException("Authentication Failed");
        }
    }
}
