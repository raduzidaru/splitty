package server.api;


import commons.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import server.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping()
    public List<User> getUsers() {
        return userService.getUsers();
    }

    @PostMapping
    public User createUser(
            @RequestBody User user
    ) {
        return userService.createUser(user);
    }

    @GetMapping("/{id}")
    public User getUserById(
            @PathVariable("id") long userId
    ) {
        return userService.getUserById(userId);
    }

    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable("id") long userId,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String accountHolderName,
            @RequestParam(required = false) String iban,
            @RequestParam(required = false) String bic
    ) {
        return userService.updateUser(userId, name, email, accountHolderName, iban, bic);
    }

    @DeleteMapping("/{id}")
    public boolean deleteUser(
            @PathVariable("id") long userId
    ) {
        return userService.deleteUser(userId);
    }

}


