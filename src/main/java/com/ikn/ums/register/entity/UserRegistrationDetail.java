package com.ikn.ums.register.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_reg_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRegistrationDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "registrationUserId")
    private String registrationUserId;

    @Column(name = "registrationOtp")
    private String registrationOtp;

    @Column(name = "isRegistrationSuccess")
    private Boolean isRegistrationSuccess;

    @Column(name = "otpExpiryTime")
    private LocalDateTime otpExpiryTime;
}
