package server.service;

import commons.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import server.database.UserRepository;

import java.util.List;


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

    public void createUser(User user) {
        userRepository.save(user);
    }

    public User getUserById(long userId) {
        if (!userRepository.existsById(userId)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No user exists with ID " + userId
            );
        }
        return userRepository.findById(userId).get();
    }

    @Transactional
    public void updateUser(long userId, String name) {
        User user = getUserById(userId);
        user.setName(name);
    }

    public void deleteUser(long userId) {
        userRepository.deleteById(userId);
    }

}
