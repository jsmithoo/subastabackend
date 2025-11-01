package com.example.subastabackend.controller.mapper;
import com.example.subastabackend.controller.dto.UserDto;
import com.example.subastabackend.controller.dto.UserParamsDto;
import com.example.subastabackend.domain.User;
import lombok.experimental.UtilityClass;

import java.util.List;
import java.util.stream.Collectors;

@UtilityClass
public class UserMapper {

    public UserDto toDto(User user){
        return UserDto
                .builder()
                .id(user.getId())
                .userName(user.getUserName())
                .build();
    }

    public User toDomain (UserDto userDto){
        return User
                .builder()
                .id(userDto.getId())
                .userName(userDto.getUserName())
                .build();
    }

    public User toDomain(UserParamsDto userParamsDto){
        return User
                .builder()
                .userName(userParamsDto.getUserName())
                .password(userParamsDto.getPassword())
                .build();
    }

    public List<UserDto> map(List<User> userList){
        return userList.stream().map(UserMapper::toDto).collect(Collectors.toList());
    }
}
