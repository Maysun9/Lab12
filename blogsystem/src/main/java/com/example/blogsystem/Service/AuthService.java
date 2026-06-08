package com.example.blogsystem.Service;

import com.example.blogsystem.DTO.RegisterDTO;
import com.example.blogsystem.Model.User;
import com.example.blogsystem.Repositroy.AuthRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthRepository authRepository;

    public void register(RegisterDTO registerDTO) {
        User user = new User();
        user.setUsername(registerDTO.getUsername());
        user.setPassword(new BCryptPasswordEncoder().encode(registerDTO.getPassword()));
        user.setRole("USER");
        authRepository.save(user);
    }
    //end auth
}
