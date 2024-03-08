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

    @SuppressWarnings("checkstyle:CyclomaticComplexity")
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

        if (user.getAccountHolderName() == null) {
            if (user.getIban() != null || user.getBic() != null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Bank information should either all be set or be left out"
                );
            }
        } else {
            if (user.getIban() == null || user.getBic() == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Bank information should either all be set or be left out"
                );
            }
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
    public User updateUser(long userId, String name, String email,
                           String accountHolderName, String iban, String bic) {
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

        if (accountHolderName != null && iban != null && bic != null) {
            user.setBankDetails(accountHolderName, iban, bic);
        } else if (!(accountHolderName == null && iban == null && bic == null)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "accountHolderName, iban and bic must either all be set or all be left out"
            );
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
