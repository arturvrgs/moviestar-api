package com.moviestar.moviestar.service;

import com.moviestar.moviestar.exceptions.NotFoundResourceException;
import com.moviestar.moviestar.model.User;
import com.moviestar.moviestar.repository.ReviewRepository;
import com.moviestar.moviestar.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository, ReviewRepository reviewRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundResourceException("User with ID ["+id+"] not found."));
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {

        if(!userRepository.existsById(id)) {
            throw new NotFoundResourceException("User with ID ["+id+"] not found.");
        }

        userRepository.deleteById(id);
    }
}
