package jsp.customer_service.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.customer_service.entity.Customer;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByEmail(String email);

    boolean existsByEmail(String email);
    
    List<Customer> findByNameContainingIgnoreCase(String name);
    
    Page<Customer> findByNameContainingIgnoreCase(
            String name, Pageable pageable);
    
    List<Customer> findByEmailContainingIgnoreCase(String email);

    List<Customer> findByPhoneContaining(String phone);
}