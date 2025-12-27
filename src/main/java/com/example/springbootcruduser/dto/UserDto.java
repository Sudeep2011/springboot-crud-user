package com.example.springbootcruduser.dto;

public class UserDto {

    private Long id;
    private String name;
    private String email;
    private String mobileNumber;

    public UserDto() {
    }

    public UserDto(Long id, String name, String email, String mobileNumber) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.mobileNumber = mobileNumber;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }
}
