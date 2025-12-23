package intern.paravam.EmailSenderTwo.Repository;

import intern.paravam.EmailSenderTwo.Entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepo extends JpaRepository<Person,Long> {

    Person findByEmail(String email);
}
