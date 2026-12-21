package com.thfood.api.repositories;

import com.thfood.api.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserModel, Long> {

    boolean existsByEmail(String email);

    boolean existsByLogin(String login);
}
