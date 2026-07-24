package com.example.musicboard.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void signup(String username, String password, String nickname){
        String encodedPassword = passwordEncoder.encode(password);
        User user = new User(username, encodedPassword, nickname);
        userRepository.save(user);
    }
}
