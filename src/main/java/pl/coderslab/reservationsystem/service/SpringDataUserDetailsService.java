package pl.coderslab.reservationsystem.service;


import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import pl.coderslab.reservationsystem.repository.UserRepository;
import pl.coderslab.reservationsystem.security.CurrentUser;

import org.springframework.security.core.userdetails.User;

import java.util.stream.Collectors;

@Service
public class SpringDataUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public SpringDataUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        pl.coderslab.reservationsystem.entity.User user =
                userRepository.findByUsername(username)
                        .orElseThrow(() ->
                                new UsernameNotFoundException(username));

        return new CurrentUser(
                user.getUsername(),
                user.getPassword(),
                user.getRoles().stream()
                        .map(role -> new SimpleGrantedAuthority(role.getName()))
                        .toList(),
                user
        );
    }

}
