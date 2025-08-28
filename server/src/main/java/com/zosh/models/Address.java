package com.zosh.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "addresses")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_id")
    private Long addressId;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "localLity", length = 100, nullable = false)
    private String localLity;

    @Column(name = "address", length = 100, nullable = false)
    private String address;

    @Column(name = "city", length = 100, nullable = false)
    private String city;

    @Column(name = "sate", length = 100, nullable = false)
    private String sate;

    @Column(name = "pin_code", length = 100, nullable = false)
    private String pinCode;

    @Column(name = "mobile", length = 100, nullable = false)
    private String mobile;

}
