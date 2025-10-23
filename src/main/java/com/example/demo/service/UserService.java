package com.example.demo.service;

import com.example.demo.dto.request.UserCreatePostRequest;
import com.example.demo.dto.request.UserFilterRequest;
import com.example.demo.dto.request.UserUpdateRequest;
import com.example.demo.dto.response.*;
import com.example.demo.entity.Post;
import com.example.demo.entity.Profile;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.specification.UserSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, RoleRepository roleRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.userMapper = userMapper;
    }

    public PageResponse<UserResponse> get(UserFilterRequest request, Pageable pageable) {
        Specification<User> spec = Specification.allOf(
                UserSpecification.hasName(request.getName()),
                UserSpecification.hasUsername(request.getUsername()),
                UserSpecification.hasAge(request.getAge())
        );
        Page<UserResponse> users = this.userRepository.findAll(pageable).map(userMapper::toDto);

        PageResponse.Meta meta = new PageResponse.Meta(
                users.getNumber(),
                users.getSize(),
                users.getTotalElements(),
                users.getTotalPages()
        );

        return new PageResponse<>(users.getContent(), meta);
    }

    @Transactional
    public UserResponse add(
            String name,
            String username,
            int age,
            String bio,
            List<UserCreatePostRequest> postRequest,
            Set<String> roleRequest
    ) {
        User user = new User(name, username, age);

        Profile profile = Profile.builder().bio(bio).build();
        user.setProfile(profile);

        List<Post> posts = postRequest.stream().map((post) -> Post.builder().title(post.getTitle()).content(post.getContent()).build()).toList();
        user.setPosts(posts);

        Set<Role> roles = roleRepository.findByCodeIn(roleRequest);
        user.setRoles(roles);

        User userCreated = userRepository.save(user);

        return userMapper.toDto(userCreated);
    }

    @Transactional
    public UserResponse update(Long userId, UserUpdateRequest request) {

        User user = userRepository.findById(userId).orElseThrow(() -> new EntityNotFoundException("Không có user bro ơi"));
        if (request.getName() != null) {
            user.setName(request.getName());
        }

        if (request.getBio() != null) {
            if (user.getProfile() != null) {
                user.getProfile().setBio(request.getBio());
            } else {
                user.setProfile(Profile.builder().bio(request.getBio()).build());
            }
        }

        if (request.getPosts() != null) {
            user.setPosts(request.getPosts().stream().map((post) -> Post.builder().title(post.getTitle()).content(post.getContent()).build()).toList());
        }

        if (request.getRoles() != null) {
            Set<Role> roles = roleRepository.findByCodeIn(request.getRoles());
            user.setRoles(roles);
        }

        User userUpdated = userRepository.save(user);

        return userMapper.toDto(userUpdated);
    }

    public PageResponse<UserResponse> getJpql(UserFilterRequest request, Pageable pageable) {
        Page<UserResponse> users = this.userRepository.findAllByRawJpql(pageable).map(userMapper::toDto);

        PageResponse.Meta meta = new PageResponse.Meta(
                users.getNumber(),
                users.getSize(),
                users.getTotalElements(),
                users.getTotalPages()
        );

        return new PageResponse<>(users.getContent(), meta);
    }
}
