package server.service;

import commons.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import server.database.UserRepository;

import java.util.List;
import java.util.Optional;


@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User createUser(User user) {
        if (user.getEmail() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No email provided"
            );
        }
        if (user.getName() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No name provided"
            );
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email is already in use"
            );
        }
        userRepository.save(user);
        return user;
    }

    public User getUserById(long userId) {
        if (userId < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid ID"
            );
        }
        Optional<User> user = userRepository.findById(userId);
        if (user.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No user exists with ID " + userId
            );
        }
        return user.get();
    }

    @Transactional
    public User updateUser(long userId, String name, String email) {
        User user = getUserById(userId);
        if (name != null) user.setName(name);
        if (email != null && !user.getEmail().equals(email)) {
            if (userRepository.existsByEmail(email)) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Email is already in use"
                );
            }
            user.setEmail(email);
        }
        return user;
    }

    public boolean deleteUser(long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No user exists with ID " + userId
            );
        }
        userRepository.deleteById(userId);
        return true;
    }

}
