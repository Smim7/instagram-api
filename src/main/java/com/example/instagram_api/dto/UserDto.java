package com.example.instagram_api.dto;

public class UserDto {
    private Integer id;
    private String username;
    private String email;
    private String name;
    private String userImage;

    public UserDto() {}

    public UserDto(Integer id, String username, String email, String name, String userImage) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.name = name;
        this.userImage = userImage;
    }
}
