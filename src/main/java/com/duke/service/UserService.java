package com.duke.service;

import com.duke.entity.Post;
import com.duke.entity.User;
import com.duke.repository.PostRepository;
import com.duke.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public UserService(UserRepository userRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    @Transactional
    public User createUser(User user) {
        if (user.getEmail() == null) {
            throw new RuntimeException("Email is required");
        }

        return userRepository.save(user);
    }

    @Transactional
    public Post createPost(Post post) {
        if (post.getTitle() == null) {
            throw new RuntimeException("Title is required");
        }

        return postRepository.save(post);
    }

    public List<User> getUsersByName(String name) {
        return userRepository.findByName(name);
    }

    public List<User> getUsersByEmailDomain(String domain) {
        return userRepository.findByEmailEndingWith(domain);
    }

    public List<Post> getPostsByUserId(Long userId) {
        return postRepository.findByUserId(userId);
    }
}
