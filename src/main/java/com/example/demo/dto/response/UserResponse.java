package com.example.demo.dto.response;

import lombok.Builder;
import lombok.Data;
import java.util.List;
import java.util.Set;

@Data
@Builder
public class UserResponse {
    private Long id;
    private String name;
    private Integer age;
    private ProfileResponse profile;
    private List<PostResponse> posts;
    private Set<RoleResponse> roles;
}
