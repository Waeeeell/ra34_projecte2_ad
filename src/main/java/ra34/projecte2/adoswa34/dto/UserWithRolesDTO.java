package ra34.projecte2.adoswa34.dto;

import ra34.projecte2.adoswa34.model.User;
import java.util.Set;
import java.util.stream.Collectors;

public class UserWithRolesDTO {
    private Long id;
    private String email;
    private Set<RoleDTO> roles;

    public UserWithRolesDTO(User user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.roles = user.getRoles().stream()
                .map(RoleDTO::new)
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

    public Set<RoleDTO> getRoles() {
        return roles;
    }

    public void setRoles(Set<RoleDTO> roles) {
        this.roles = roles;
    }
}
