package by.javaguru.profiler.security.service;

import by.javaguru.profiler.persistence.model.User;
import by.javaguru.profiler.persistence.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;

    private final Lock authoritiesLock = new ReentrantLock();

    @Setter
    private Boolean isAdmin = false;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = findUserByEmail(email);
        List<GrantedAuthority> authorities = getAuthorities();

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                authorities
        );
    }

    private User findUserByEmail(String email) {
        return Optional.ofNullable(userRepository.findByEmail(email))
                .orElseThrow(() -> new UsernameNotFoundException(email));
    }

    private List<GrantedAuthority> getAuthorities() {
        try{
            List<GrantedAuthority> authorities = new ArrayList<>();
            authorities.add(new SimpleGrantedAuthority("USER"));
            authoritiesLock.lock();
            if(isAdmin){
                authorities.add(new SimpleGrantedAuthority("ADMIN"));
                isAdmin = false;
            }
            else{
                isAdmin = true;
            }
            return authorities;
        }finally {
            authoritiesLock.unlock();
        }
    }
}
