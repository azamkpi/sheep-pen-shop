package uz.azam.sheeppen.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.azam.sheeppen.domain.Customer;
import uz.azam.sheeppen.repo.CustomerRepository;
import uz.azam.sheeppen.util.PhoneUtils;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    @Transactional
    public void save(Long tgUserId, String phone, String fullName) {
        if (tgUserId == null) return;

        Customer c = customerRepository.findById(tgUserId).orElseGet(() -> {
            Customer n = new Customer();
            n.setTgUserId(tgUserId);
            return n;
        });

        if (phone != null && !phone.isBlank()) {
            c.setPhone(PhoneUtils.normalize(phone));
        }
        if (fullName != null && !fullName.isBlank()) {
            c.setFullName(fullName);
        }
        c.setUpdatedAt(LocalDateTime.now());
        customerRepository.save(c);
    }

    @Transactional(readOnly = true)
    public Optional<Customer> find(Long tgUserId) {
        return tgUserId == null ? Optional.empty() : customerRepository.findById(tgUserId);
    }
}
