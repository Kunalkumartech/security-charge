package com.ev.charge.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name= "USER_DETAILS", schema = "evenergy" )
@Data
@NoArgsConstructor

public class Users {

    @Id
    @Column(name = "user_id")
    private long userId;
    @Column(name = "username")
    private String userName;
    private String email;
    private String password;
}
