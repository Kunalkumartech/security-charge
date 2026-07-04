package com.ev.charge.repository;

import com.ev.charge.dto.Users;
import com.ev.charge.entity.UserDetailsData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AuthSecureRepository {

    @Autowired
    AuthRepository authRepository;


    public Users save(UserDetailsData entity) {
        Users users = new Users();
        users.setUserId(100L);
        users.setUserName(entity.username());
        users.setEmail(entity.email());
        users.setPassword(entity.password());
        return authRepository.save(users);
    }

    public Optional<Users> findById(Long aLong) {
        return Optional.of(authRepository.findById(aLong).orElseThrow());
    }

    public Optional<Users> findByUserName(String name) {
        return Optional.of(authRepository.findByUserName(name).orElseThrow());
    }



    public List<Users> getAllUsers() {
        return authRepository.findAll();
    }
}
