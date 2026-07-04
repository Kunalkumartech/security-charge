package com.ev.charge.repository;

import com.ev.charge.dto.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthRepository extends JpaRepository<Users,Long> {
    Optional<Users> findByUserName(String username);
}
