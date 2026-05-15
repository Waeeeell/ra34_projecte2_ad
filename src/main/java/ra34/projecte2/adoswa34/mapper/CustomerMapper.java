package ra34.projecte2.adoswa34.mapper;

import ra34.projecte2.adoswa34.dto.CustomerDTO;
import ra34.projecte2.adoswa34.model.Customer;

public class CustomerMapper {

    public static CustomerDTO toDTO(Customer customer) {
        if (customer == null)
            return null;
        return new CustomerDTO(customer);
    }

    public static Customer toEntity(CustomerDTO dto) {
        if (dto == null)
            return null;
        Customer customer = new Customer();
        customer.setId(dto.getId());
        customer.setFirstName(dto.getFirstName());
        customer.setLastName(dto.getLastName());
        customer.setPhone(dto.getPhone());
        return customer;
    }
}
