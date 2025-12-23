package intern.paravam.EmailSenderTwo.Config;

import intern.paravam.EmailSenderTwo.Entity.Person;
import intern.paravam.EmailSenderTwo.Repository.PersonRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsImpl implements UserDetailsService {

    @Autowired
    private PersonRepo personRepo;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Person person = personRepo.findByEmail(email);

        if(person == null){
            throw new UsernameNotFoundException("User not found");
        }
        else {
            UserDetails userDetails = User.builder()
                    .username(person.getEmail())
                    .password(person.getPassword())
                    .build();
            return userDetails;
        }
    }
}
