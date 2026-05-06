package pl.coderslab.reservationsystem.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pl.coderslab.reservationsystem.entity.Role;
import pl.coderslab.reservationsystem.entity.User;
import pl.coderslab.reservationsystem.repository.RoleRepository;
import pl.coderslab.reservationsystem.repository.UserRepository;

import java.util.List;
import java.util.Set;

@Service
public class UserService {


    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User createUser(String username, String rawPassword) {
        Role userRole = roleRepository.findByName("ROLE_USER");

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRoles(Set.of(userRole));

        return userRepository.save(user);
    }

    public User createAdmin(String username, String rawPassword) {
        Role adminRole = roleRepository.findByName("ROLE_ADMIN");

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRoles(Set.of(adminRole));

        return userRepository.save(user);
    }


}