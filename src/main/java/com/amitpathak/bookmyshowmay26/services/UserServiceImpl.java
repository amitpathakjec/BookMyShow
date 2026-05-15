package com.amitpathak.bookmyshowmay26.services;

import com.amitpathak.bookmyshowmay26.models.User;
import com.amitpathak.bookmyshowmay26.repositories.UserRepository;
import org.springframework.stereotype.Service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    /*
     * This is a bad way of implementing/integrating bcryptpasswordencoder.
     * Better way would be to inject and create a bean.
     * Since 'Bean' definitions would be covered in project module, for now we go with this version
     * */
    BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User registerUser(String name, String email, String password)
    {
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isPresent()) {
            throw new RuntimeException("User already exists");
        }
        User newUser = new User();
        newUser.setEmail(email);
        newUser.setName(name);
        newUser.setPassword(bCryptPasswordEncoder.encode(password));
        return userRepository.save(newUser);
    }
}
