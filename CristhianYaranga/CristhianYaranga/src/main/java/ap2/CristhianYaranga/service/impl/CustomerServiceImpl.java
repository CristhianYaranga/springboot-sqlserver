package ap2.CristhianYaranga.service.impl;

import ap2.CristhianYaranga.model.Customer;
import ap2.CristhianYaranga.repository.CustomerRepository;
import ap2.CristhianYaranga.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Autowired
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public List<Customer> findAll() {
        log.info("Listando Datos: ");
        return customerRepository.findAll();
    }

    @Override
    public List<Customer> findByState(String state) {
        log.info("Listando Datos por Estado: " + state);
        return customerRepository.findByState(state);
    }

    @Override
    public Optional<Customer> findById(Long id) {
        log.info("Listando Datos por ID: " + id);
        if (id == null) {
            throw new IllegalArgumentException("ID no puede ser nulo");
        }
        return customerRepository.findById(id);
    }

    @Override
    public Customer save(Customer customer) {
        log.info("Registrondo Datos: " + customer.toString());
        customer.setState("A");
        customer.setCreatedAt(LocalDateTime.now());
        return customerRepository.save(customer);
    }

    @Override
    public Customer update(Customer customer) {
        log.info("Editando Datos: " + customer.toString());

        Long customerId = customer.getId();
        if (customerId == null) {
            throw new IllegalArgumentException("ID del cliente no puede ser nulo");
        }
        Customer existing = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + customerId));

        customer.setCreatedAt(existing.getCreatedAt());

        customer.setState("A");
        customer.setUpdatedAt(LocalDateTime.now());
        return customerRepository.save(customer);
    }

    @Override
    public Customer delete(Long id) {
        log.info("Eliminando Datos: " + id);
        if (id == null) {
            throw new IllegalArgumentException("ID no puede ser nulo");
        }
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        customer.setState("I");
        customer.setDeletedAt(LocalDateTime.now());
        return customerRepository.save(customer);
    }

    @Override
    public Customer restore(Long id) {
        log.info("Restaurando Datos: " + id);
        if (id == null) {
            throw new IllegalArgumentException("ID no puede ser nulo");
        }
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        customer.setState("A");
        customer.setRestoredAt(LocalDateTime.now());  // Establecer la fecha de restauración
        return customerRepository.save(customer);
    }

}
