package com.sk.app.rolebasedauth.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userId;
    
    @Column
    private String username;
    
    @Column
    private String password;
    
    @Column
    private String role;
    
    @Column
    private String email;
    
    @Column
    private String phone;
    
}
