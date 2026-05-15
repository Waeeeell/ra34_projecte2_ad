package ra34.projecte2.adoswa34.dto;

import ra34.projecte2.adoswa34.model.User;

public class UserWithCustomerDTO {
    private Long id;
    private String email;
    private CustomerDTO customer;

    public UserWithCustomerDTO(User user) {
        this.id = user.getId();
        this.email = user.getEmail();
        if (user.getCustomer() != null) {
            this.customer = new CustomerDTO(user.getCustomer());
        }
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

    public CustomerDTO getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDTO customer) {
        this.customer = customer;
    }
}
