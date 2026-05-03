package ra34.projecte2.adoswa34.repository;

import ra34.projecte2.adoswa34.model.Product;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingAndStatusTrue(String prefix);

    List<Product> findByStatusTrue(Sort sort);

    @Query("SELECT p FROM Product p WHERE p.price >= :priceMin AND p.price <= :priceMax AND p.status = true")
    List<Product> findByPriceRange(@Param("priceMin") BigDecimal priceMin,
            @Param("priceMax") BigDecimal priceMax,
            Pageable pageable);

    @Query("SELECT p FROM Product p WHERE p.status = true ORDER BY (p.rating / p.price) DESC")
    List<Product> findTopValueProducts(Pageable pageable);
}
