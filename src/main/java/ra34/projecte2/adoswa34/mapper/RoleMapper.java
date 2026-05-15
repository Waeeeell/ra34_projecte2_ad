package ra34.projecte2.adoswa34.mapper;

import ra34.projecte2.adoswa34.dto.RoleDTO;
import ra34.projecte2.adoswa34.model.Role;

public class RoleMapper {

    public static RoleDTO toDTO(Role role) {
        if (role == null)
            return null;
        return new RoleDTO(role);
    }

    public static Role toEntity(RoleDTO dto) {
        if (dto == null)
            return null;
        Role role = new Role();
        role.setId(dto.getId());
        role.setName(dto.getName());
        return role;
    }
}
