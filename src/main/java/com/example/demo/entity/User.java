package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "Name is required")
    private String name;
    @Column(unique = true, nullable = false)
    @Email(message = "Enter a valid email") @NotBlank(message = "Email is required")
    private String email;
    @NotBlank(message = "Password is required") @Size(min = 4, message = "Password must contain at least 4 characters")
    private String password;
    @NotBlank(message = "Phone is required")
    private String phone;
    public User() {}
    public User(Integer id, String name, String email, String password, String phone) { this.id=id; this.name=name; this.email=email; this.password=password; this.phone=phone; }
    public Integer getId(){return id;} public void setId(Integer id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public String getPassword(){return password;} public void setPassword(String password){this.password=password;}
    public String getPhone(){return phone;} public void setPhone(String phone){this.phone=phone;}
}
