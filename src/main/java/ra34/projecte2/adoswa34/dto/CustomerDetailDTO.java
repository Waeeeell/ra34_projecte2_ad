package ra34.projecte2.adoswa34.dto;

import ra34.projecte2.adoswa34.model.Address;
import java.util.Set;
import java.util.stream.Collectors;

public class CustomerDetailDTO {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String phone;
    private Set<AddressDTO> addresses;

    public CustomerDetailDTO(ra34.projecte2.adoswa34.model.Customer customer) {
        this.id = customer.getId();
        this.email = customer.getUser().getEmail();
        this.firstName = customer.getFirstName();
        this.lastName = customer.getLastName();
        this.phone = customer.getPhone();
        this.addresses = customer.getAddresses().stream()
                .map(AddressDTO::new)
                .collect(Collectors.toSet());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Set<AddressDTO> getAddresses() {
        return addresses;
    }

    public void setAddresses(Set<AddressDTO> addresses) {
        this.addresses = addresses;
    }
}
