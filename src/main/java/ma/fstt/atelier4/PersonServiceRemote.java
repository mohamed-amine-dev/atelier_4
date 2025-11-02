package ma.fstt.atelier4;

import jakarta.ejb.Remote;
import java.util.List;

@Remote
public interface PersonServiceRemote {
    Person createPerson(String name, String email);

    List<Person> listPersons();
}
