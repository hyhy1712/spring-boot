package com.example.demo.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserCreatePostRequest {

    @NotNull(message = "Bắt buộc phải có trường title")
    @NotBlank(message = "Không được để trống title nha")
    private String title;

    @NotNull(message = "Bắt buộc phải có trường content")
    @NotBlank(message = "Không được để trống content nha")
    private String content;

}
