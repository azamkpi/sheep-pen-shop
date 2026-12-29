package uz.azam.sheeppen.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import uz.azam.sheeppen.domain.ProductVariant;

public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {
}
