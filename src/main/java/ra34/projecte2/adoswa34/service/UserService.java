package ra34.projecte2.adoswa34.service;

import ra34.projecte2.adoswa34.dto.CreateUserRequest;
import ra34.projecte2.adoswa34.dto.UserDTO;
import ra34.projecte2.adoswa34.dto.UserWithCustomerDTO;
import ra34.projecte2.adoswa34.dto.UserWithRolesDTO;
import ra34.projecte2.adoswa34.model.Customer;
import ra34.projecte2.adoswa34.model.Role;
import ra34.projecte2.adoswa34.model.User;
import ra34.projecte2.adoswa34.repository.UserRepository;
import ra34.projecte2.adoswa34.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Transactional
    public UserDTO createUser(CreateUserRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists: " + request.getEmail());
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        Customer customer = new Customer();
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setPhone(request.getPhone());
        customer.setUser(user);

        user.setCustomer(customer);
        User savedUser = userRepository.save(user);

        return new UserDTO(savedUser);
    }

    @Transactional(readOnly = true)
    public UserWithCustomerDTO getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        return new UserWithCustomerDTO(user);
    }

    @Transactional
    public UserWithRolesDTO addRolesToUser(Long userId, Set<Long> roleIds) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        for (Long roleId : roleIds) {
            Role role = roleRepository.findById(roleId)
                    .orElseThrow(() -> new RuntimeException("Role not found with id: " + roleId));
            user.getRoles().add(role);
        }

        User updatedUser = userRepository.save(user);
        return new UserWithRolesDTO(updatedUser);
    }

    @Transactional
    public UserWithRolesDTO removeRolesFromUser(Long userId, Set<Long> roleIds) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        for (Long roleId : roleIds) {
            Role role = roleRepository.findById(roleId)
                    .orElseThrow(() -> new RuntimeException("Role not found with id: " + roleId));
            user.getRoles().remove(role);
        }

        User updatedUser = userRepository.save(user);
        return new UserWithRolesDTO(updatedUser);
    }
}
