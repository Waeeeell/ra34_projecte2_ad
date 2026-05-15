package ra34.projecte2.adoswa34.mapper;

import ra34.projecte2.adoswa34.dto.AddressDTO;
import ra34.projecte2.adoswa34.model.Address;

public class AddressMapper {

    public static AddressDTO toDTO(Address address) {
        if (address == null)
            return null;
        return new AddressDTO(address);
    }

    public static Address toEntity(AddressDTO dto) {
        if (dto == null)
            return null;
        Address address = new Address();
        address.setId(dto.getId());
        address.setStreet(dto.getStreet());
        address.setCity(dto.getCity());
        address.setPostalCode(dto.getPostalCode());
        address.setCountry(dto.getCountry());
        return address;
    }
}
