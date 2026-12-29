package uz.azam.sheeppen.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.azam.sheeppen.domain.OrderRequest;

public interface OrderRequestRepository extends JpaRepository<OrderRequest, Long> {
}
