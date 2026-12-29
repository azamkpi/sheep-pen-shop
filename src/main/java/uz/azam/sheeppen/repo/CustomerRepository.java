package uz.azam.sheeppen.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.azam.sheeppen.domain.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
