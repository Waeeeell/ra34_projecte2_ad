package ra34.projecte2.adoswa34.mapper;

import ra34.projecte2.adoswa34.dto.UserDTO;
import ra34.projecte2.adoswa34.model.User;

public class UserMapper {

    public static UserDTO toDTO(User user) {
        if (user == null)
            return null;
        return new UserDTO(user);
    }

    public static User toEntity(UserDTO dto) {
        if (dto == null)
            return null;
        User user = new User();
        user.setId(dto.getId());
        user.setEmail(dto.getEmail());
        return user;
    }
}
