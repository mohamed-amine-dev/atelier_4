package ma.fstt.atelier4;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless(name = "PersonServiceBean")
public class PersonServiceBean implements PersonServiceRemote {

    @PersistenceContext(unitName = "default")
    private EntityManager em;

    @Override
    public Person createPerson(String name, String email) {
        Person p = new Person(name, email);
        em.persist(p);
        return p;
    }

    @Override
    public List<Person> listPersons() {
        return em.createQuery("SELECT p FROM Person p", Person.class).getResultList();
    }
}
