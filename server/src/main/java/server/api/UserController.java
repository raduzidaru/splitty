package server.api;


import commons.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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
            @PathVariable("id") Long userId
    ) {
        return userService.getUserById(userId);
    }

    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable("id") Long userId,
            @RequestBody(required = true) User user
    ) {
        return userService.updateUser(userId, user);
    }

    @DeleteMapping("/{id}")
    public boolean deleteUser(
            @PathVariable("id") Long userId
    ) {
        return userService.deleteUser(userId);
    }

    @MessageMapping("{event_id}/newUser") // app/newUser
    @SendTo("/topic/{event_id}/newUser")
    public User addMessage(User u){
        createUser(u);
        return u;
    }

    @MessageMapping("{event_id}/editUser")
    @SendTo("/topic/{event_id}/editUser")
    public User addMessageEdit(@DestinationVariable("event_id")Long eventId, User user) {
        return updateUser(user.getId(), user);
    }
}


