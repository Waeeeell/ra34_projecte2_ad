package ra34.projecte2.adoswa34.repository;

import ra34.projecte2.adoswa34.model.Product;
import ra34.projecte2.adoswa34.model.ProductCondition;
import org.springframework.data.domain.Page;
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

    List<Product> findByConditionAndStatusTrue(ProductCondition condition);

    List<Product> findByStatusTrue(Sort sort);

    Page<Product> findByStatusTrue(Pageable pageable);

    @Query("SELECT p FROM Product p WHERE p.price >= :priceMin AND p.price <= :priceMax AND p.status = true")
    List<Product> findByPriceRange(@Param("priceMin") BigDecimal priceMin,
            @Param("priceMax") BigDecimal priceMax,
            Pageable pageable);

    @Query("SELECT p FROM Product p WHERE p.status = true ORDER BY (p.rating / p.price) DESC")
    List<Product> findTopValueProducts(Pageable pageable);

    @Query("SELECT p FROM Product p WHERE p.rating >= :ratingMin AND p.rating <= :ratingMax AND p.status = true")
    List<Product> findByRatingRange(@Param("ratingMin") BigDecimal ratingMin,
            @Param("ratingMax") BigDecimal ratingMax,
            Pageable pageable);

    @Query("SELECT p FROM Product p WHERE p.condition = :condition AND p.status = true AND p.rating IS NOT NULL ORDER BY p.rating DESC")
    List<Product> findTopNewRatedProducts(@Param("condition") ProductCondition condition, Pageable pageable);
}
