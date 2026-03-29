package ap2.CristhianYaranga.repository;

import ap2.CristhianYaranga.model.Customer;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    List<Customer> findByState(String state);
    
}
