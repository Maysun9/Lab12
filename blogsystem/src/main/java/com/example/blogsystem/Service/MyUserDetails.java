package com.example.blogsystem.Service;

import com.example.blogsystem.Repositroy.AuthRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MyUserDetails implements UserDetailsService {
    private final AuthRepository authRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        com.example.blogsystem.Model.User user = authRepository.findUserByUsername(username);
        if (user == null)
            throw new UsernameNotFoundException("Wrong name or password user not found");
        return user;
    }

}
