package com.example.demo.mapper;

import com.example.demo.dto.response.ProfileResponse;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.entity.Profile;
import com.example.demo.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {PostMapper.class, RoleMapper.class})
public interface UserMapper {
    UserResponse toDto(User user);

    default ProfileResponse mapProfile(Profile profile) {
        return profile != null ? new ProfileResponse(profile.getBio()) : null;
    }
}