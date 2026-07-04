package com.ev.charge.controller;

import com.ev.charge.dto.Users;
import com.ev.charge.entity.AuthDetails;
import com.ev.charge.entity.UserDetailsData;
import com.ev.charge.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthService authService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/registration")
    public Users getAuthentication(@RequestBody UserDetailsData userDetails) {
        return authService.saveRegistorUser(userDetails);

    }

    @GetMapping("/users")
    public List<Users> getAuthentication() {
        return authService.getAllUsers();

    }

    @PostMapping("/token")
    public String getToken(@RequestBody UserDetailsData authDetails) {
       authenticationManager.authenticate(
               new UsernamePasswordAuthenticationToken(authDetails.username(), authDetails.password())
        );
        return authService.getToken(authDetails);
    }

    @PostMapping("/login")
    public String login(@RequestBody AuthDetails authDetails) {
        return "";
    }
}
