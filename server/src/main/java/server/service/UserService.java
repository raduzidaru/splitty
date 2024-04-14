package server.service;

import commons.BankDetails;
import commons.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import server.database.EventRepository;
import server.database.UserRepository;

import java.util.List;
import java.util.Optional;


@Service
public class UserService {
    private final UserRepository userRepository;
    private final EventRepository eventRepository;

    @Autowired
    public UserService(UserRepository userRepository,
                       EventRepository eventRepository) {
        this.userRepository = userRepository;
        this.eventRepository = eventRepository;
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User createUser(User user) {
//        if (user.getEmail() == null) {
//            throw new ResponseStatusException(
//                    HttpStatus.BAD_REQUEST,
//                    "No email provided"
//            );
//        }
        if (user.getName() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No name provided"
            );
        }

//        if (userRepository.existsByEmail(user.getEmail())) {
//            throw new ResponseStatusException(
//                    HttpStatus.BAD_REQUEST,
//                    "Email is already in use"
//            );
//        }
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
    public User updateUser(long userId, User user) {
        User oldUser = getUserById(userId);
        if (user.getName() != null) oldUser.setName(user.getName());
        if (user.getEmail() != null && !oldUser.getEmail().equals(user.getEmail())) {
            if (userRepository.existsByEmail(user.getEmail())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Email is already in use"
                );
            }
            oldUser.setEmail(user.getEmail());
        }
        // You can't remove bank details though the API now... but that's
        // not a requirement either, so, whatever
        BankDetails bd = user.getBankDetails();
        if (bd != null) {
            if (bd.getAccountHolder() == null || bd.getIban() == null || bd.getBic() == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Incomplete bank details"
                );
            }
            oldUser.setBankDetails(bd);
        }

        return oldUser;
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
