package com.thfood.api.services;

import com.thfood.api.dtos.UserRecordDto;
import com.thfood.api.models.UserModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserService {
    List<UserModel> findAll();

    boolean existsByEmail(String email);

    boolean existsByLogin(String login);

    UserModel registerUser(UserRecordDto userRecordDto);

    Optional<UserModel> findById(Long userId);

    void delete(UserModel userModel);
}
