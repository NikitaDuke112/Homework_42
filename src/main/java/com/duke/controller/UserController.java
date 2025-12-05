package com.duke.controller;

import com.duke.entity.Post;
import com.duke.entity.User;
import com.duke.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping("/users/name/{name}")
    public List<User> getUsersByName(@PathVariable("name") String name) {
        return userService.getUsersByName(name);
    }

    @GetMapping("/users/domain/{domain}")
    public List<User> getUsersByDomain(@PathVariable("domain") String domain) {
        return userService.getUsersByEmailDomain(domain);
    }

    @PostMapping("/posts")
    public Post createPost(@RequestBody Post post) {
        return userService.createPost(post);
    }

    @GetMapping("/posts/user/{userId}")
    public List<Post> getPostsByUserId(@PathVariable("userId") Long userId) {
        return userService.getPostsByUserId(userId);
    }
}
