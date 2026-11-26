package com.rjcompany.blog_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.rjcompany.blog_app.entity.Role;
import lombok.Data;

@Data
public class UserDto {
    private int id;
    private String name;
    private String email;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Role role;
    private Boolean enabled;
}
