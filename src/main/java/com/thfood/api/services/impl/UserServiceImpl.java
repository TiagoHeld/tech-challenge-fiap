package com.thfood.api.services.impl;

import com.thfood.api.dtos.UserRecordDto;
import com.thfood.api.enums.UserType;
import com.thfood.api.exceptions.NotFoundExceptions;
import com.thfood.api.models.Adress;
import com.thfood.api.models.UserModel;
import com.thfood.api.repositories.UserRepository;
import com.thfood.api.services.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<UserModel> findAll() {
        return userRepository.findAll();
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByLogin(String login) {
        return userRepository.existsByLogin(login);
    }

    @Override
    public UserModel registerUser(UserRecordDto userRecordDto) {
        var userModel = new UserModel();
        BeanUtils.copyProperties(userRecordDto, userModel);
        userModel.setUserType(UserType.CUSTOMER);
        userModel.setLastUpdateDate(LocalDateTime.now(ZoneId.of("UTC")));

        var adressModel = new Adress();
        BeanUtils.copyProperties(
                userRecordDto.adress(), adressModel
        );

        userModel.setAdress(adressModel);
        return userRepository.save(userModel);
    }

    @Override
    public Optional<UserModel> findById(Long userId) {
        Optional<UserModel> userModelOptional = userRepository.findById(userId);

        if (userModelOptional.isEmpty()) {
            throw new NotFoundExceptions("Error: User not found.");
        }

        return userModelOptional;
    }

    @Override
    public void delete(UserModel userModel) {
        userRepository.delete(userModel);
    }
}
