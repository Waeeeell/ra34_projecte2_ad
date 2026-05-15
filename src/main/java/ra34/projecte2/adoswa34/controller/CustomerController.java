package ra34.projecte2.adoswa34.controller;

import ra34.projecte2.adoswa34.dto.CustomerDetailDTO;
import ra34.projecte2.adoswa34.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @DeleteMapping("/{customerId}/addresses")
    public ResponseEntity<CustomerDetailDTO> deleteAllAddresses(@PathVariable Long customerId) {
        CustomerDetailDTO customer = customerService.deleteAllAddresses(customerId);
        return ResponseEntity.ok(customer);
    }

    @GetMapping
    public ResponseEntity<List<CustomerDetailDTO>> getAllCustomers() {
        List<CustomerDetailDTO> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(customers);
    }
}
