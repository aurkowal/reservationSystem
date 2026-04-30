package pl.coderslab.reservationsystem.controllers;

import org.springframework.web.bind.annotation.*;
import pl.coderslab.reservationsystem.entity.User;
import pl.coderslab.reservationsystem.repository.UserRepository;
import pl.coderslab.reservationsystem.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable("id") Long id) {
        return userService.getById(id);
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.create(user);
    }

}
