package ra34.projecte2.adoswa34.dto;

import ra34.projecte2.adoswa34.model.Address;
import java.util.List;

public class AddressListRequest {
    private List<Address> addresses;

    public List<Address> getAddresses() {
        return addresses;
    }

    public void setAddresses(List<Address> addresses) {
        this.addresses = addresses;
    }
}
