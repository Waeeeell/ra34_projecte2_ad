package ra34.projecte2.adoswa34.service;

import ra34.projecte2.adoswa34.dto.CustomerDetailDTO;
import ra34.projecte2.adoswa34.model.Address;
import ra34.projecte2.adoswa34.model.Customer;
import ra34.projecte2.adoswa34.repository.CustomerRepository;
import ra34.projecte2.adoswa34.repository.AddressRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Set;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final AddressRepository addressRepository;

    public CustomerService(CustomerRepository customerRepository, AddressRepository addressRepository) {
        this.customerRepository = customerRepository;
        this.addressRepository = addressRepository;
    }

    @Transactional
    public CustomerDetailDTO deleteAllAddresses(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + customerId));

        customer.getAddresses().clear();
        customerRepository.save(customer);

        return new CustomerDetailDTO(customer);
    }

    @Transactional(readOnly = true)
    public List<CustomerDetailDTO> getAllCustomers() {
        return customerRepository.findAll().stream()
                .map(CustomerDetailDTO::new)
                .toList();
    }
}
