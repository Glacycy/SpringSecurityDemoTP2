package fr.digi.springsecuritydemotp2.service;

import fr.digi.springsecuritydemotp2.DTO.UserApp;
import fr.digi.springsecuritydemotp2.entity.UserAppEntity;
import fr.digi.springsecuritydemotp2.repository.UserAppRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class UserAppService {

    @Autowired
    private UserAppRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserAppEntity createUser(UserApp userDto) {
        if (userRepository.existsByUsername(userDto.getUsername())) {
            throw new RuntimeException("Username déjà existant: " + userDto.getUsername());
        }

        String encodedPassword = passwordEncoder.encode(userDto.getPassword());

        UserAppEntity userEntity = new UserAppEntity(userDto.getUsername(), encodedPassword);

        return userRepository.save(userEntity);
    }

    public boolean authenticateUser(String username, String password) {
        Optional<UserAppEntity> userOpt = userRepository.findByUsername(username);

        if (userOpt.isEmpty()) {
            return false;
        }

        UserAppEntity user = userOpt.get();
        return passwordEncoder.matches(password, user.getPassword());
    }

    public Optional<UserAppEntity> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}