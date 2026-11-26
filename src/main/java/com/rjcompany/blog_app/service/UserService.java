package com.rjcompany.blog_app.service;

import com.rjcompany.blog_app.dto.UserDto;

public interface UserService {
    UserDto registerUser(UserDto userDto);

    UserDto delete(Long userId);
}
