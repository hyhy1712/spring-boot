package com.example.demo.dto.request;

import com.example.demo.validation.annotation.ValidPassword;
import com.example.demo.validation.group.OnCreate;
import com.example.demo.validation.group.OnUpdate;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
public class UserCreateRequest {

    @NotNull(message = "Bắt buộc phải có trường name")
    @NotBlank(message = "Không được để trống name nha")
    String name;

    @NotNull(message = "Bắt buộc phải có username name")
    @NotBlank(message = "Không được để trống username nha")
    String username;

    @Min(value = 18, message = "Tuổi phải >= 18")
    int age;

    String bio;

    @Valid
    List<UserCreatePostRequest> posts;

    Set<String> roles;

    @ValidPassword(groups = {OnUpdate.class})
    String password;
}
