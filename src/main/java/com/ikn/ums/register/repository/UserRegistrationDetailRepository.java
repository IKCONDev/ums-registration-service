package com.ikn.ums.register.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ikn.ums.register.entity.UserRegistrationDetail;

@Repository
	public interface UserRegistrationDetailRepository extends JpaRepository<UserRegistrationDetail, Long> {

		UserRegistrationDetail findByRegistrationUserId(String registrationUserId);
		
	}


