package ra34.projecte2.adoswa34.repository;

import ra34.projecte2.adoswa34.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}
