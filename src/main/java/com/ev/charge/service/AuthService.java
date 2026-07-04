package com.ev.charge.service;

import com.ev.charge.dto.Users;
import com.ev.charge.entity.UserDetailsData;
import com.ev.charge.repository.AuthSecureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    AuthSecureRepository authRepositoryImpl;

    @Autowired
    JwtService jwtService;

    public Users saveRegistorUser(UserDetailsData userDetailsData) {

        return authRepositoryImpl.save(userDetailsData);

    }

    public List<Users> getAllUsers() {
        return authRepositoryImpl.getAllUsers();
    }

    public String getToken(UserDetailsData userDetailsData) {
       // Optional<Users> users =
             //   authRepositoryImpl.findById(Long.valueOf(userDetailsData.userid()));
       // if(users.isPresent()) {
          //  Users user = users.get();
          //  if(user.getPassword().equals(userDetailsData.password())){
                return jwtService.getToken(userDetailsData.username());
          //  }
       // }
       // return "User is not valid";
    }
}
