package pl.coderslab.reservationsystem.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import pl.coderslab.reservationsystem.entity.User;
import pl.coderslab.reservationsystem.repository.UserRepository;
import pl.coderslab.reservationsystem.security.CurrentUser;
import pl.coderslab.reservationsystem.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/create-user-test")
    @PreAuthorize("hasRole('ADMIN')")
    public String createUserTest() {
        userService.createUser("jan", "jan123");
        return "User jan created";
    }



    @PostMapping("/bootstrap-admin")
    @PreAuthorize("permitAll()")
    public User bootstrapAdmin() {
        return userService.createAdmin("admin", "admin");
    }


    @PostMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public User createAdmin(@RequestBody User user) {
        return userService.createAdmin(
                user.getUsername(),
                user.getPassword()
        );
    }


    @PostMapping("/user")
    @PreAuthorize("hasRole('ADMIN')")
    public User createUser(@RequestBody User user) {
        return userService.createUser(
                user.getUsername(),
                user.getPassword()
        );
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String showAdminInfo() {
        return "Jestem zalogowany jako admin";
    }

    @GetMapping("/user")
    @PreAuthorize("hasRole('USER')")
    public String showUserInfo() {
        return "Jestem zalogowany jako user";
    }


    @GetMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public String me(@AuthenticationPrincipal Object principal) {

        if (!(principal instanceof CurrentUser currentUser)) {
            throw new IllegalStateException("Principal is not CurrentUser");
        }

        pl.coderslab.reservationsystem.entity.User user = currentUser.getUser();

        return "Zalogowany jako: " + user.getUsername();
    }


    @GetMapping("/me-current")
    public String me(@AuthenticationPrincipal CurrentUser currentUser) {

        pl.coderslab.reservationsystem.entity.User user =
                currentUser.getUser();

        return user.toString();
    }







}
