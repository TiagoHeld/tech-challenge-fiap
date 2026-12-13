package com.thfood.api.dtos;

public record UserRecordDto(
        String name,
        String email,
        String login,
        String password,
        String oldpassword,
        AdressRecordDto adress
) {
}
