package com.example.demo.dto.request;

import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;
import java.util.Set;

public class UserUpdateRequest extends UserCreateRequest{
    private Integer age;
    private String name;
    private String bio;

    @Valid
    List<UserCreatePostRequest> posts;

    Set<String> roles;
}
