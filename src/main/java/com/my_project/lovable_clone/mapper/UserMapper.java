package com.my_project.lovable_clone.mapper;

import com.my_project.lovable_clone.dto.auth.SignupRequest;
import com.my_project.lovable_clone.dto.auth.UserProfileResponse;
import com.my_project.lovable_clone.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(SignupRequest request);

    UserProfileResponse toUserProfileResponse(User user);
}
