package com.zosh.models;

import java.util.List;

import com.zosh.domains.USER_ROLE;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "email", length = 150, nullable = false)
    private String email;

    @Column(name = "password", length = 150, nullable = false)
    private String password;

    @Column(name = "full_name", length = 100, nullable = true)
    private String fullName;

    @Column(name = "mobile", length = 10, nullable = true)
    private String mobile;

    @Column(name = "role", nullable = false)
    private USER_ROLE role = USER_ROLE.ROLE_CUSTOMER;

    private List<Address> address;

    private List<Coupon> usedCoupons;
}
