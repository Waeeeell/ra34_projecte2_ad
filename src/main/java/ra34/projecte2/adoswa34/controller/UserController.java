package ra34.projecte2.adoswa34.controller;

import ra34.projecte2.adoswa34.dto.CreateUserRequest;
import ra34.projecte2.adoswa34.dto.UserDTO;
import ra34.projecte2.adoswa34.dto.UserWithCustomerDTO;
import ra34.projecte2.adoswa34.dto.UserRolesRequest;
import ra34.projecte2.adoswa34.dto.UserWithRolesDTO;
import ra34.projecte2.adoswa34.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserDTO> createUser(@RequestBody CreateUserRequest request) {
        try {
            UserDTO user = userService.createUser(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        } catch (RuntimeException e) {
            throw e;
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserWithCustomerDTO> getUserById(@PathVariable Long userId) {
        UserWithCustomerDTO user = userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/{userId}/roles")
    public ResponseEntity<UserWithRolesDTO> addRoles(@PathVariable Long userId, @RequestBody UserRolesRequest request) {
        Set<Long> roleIds = new HashSet<>(request.getRoleIds());
        UserWithRolesDTO user = userService.addRolesToUser(userId, roleIds);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{userId}/roles")
    public ResponseEntity<UserWithRolesDTO> removeRoles(@PathVariable Long userId,
            @RequestBody UserRolesRequest request) {
        Set<Long> roleIds = new HashSet<>(request.getRoleIds());
        UserWithRolesDTO user = userService.removeRolesFromUser(userId, roleIds);
        return ResponseEntity.ok(user);
    }
}
