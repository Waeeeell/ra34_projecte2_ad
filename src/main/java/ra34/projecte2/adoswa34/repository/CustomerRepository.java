package ra34.projecte2.adoswa34.repository;

import ra34.projecte2.adoswa34.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
