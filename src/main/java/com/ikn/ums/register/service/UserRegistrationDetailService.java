package com.ikn.ums.register.service;
import java.util.List;

import com.ikn.ums.register.dto.UserRegistrationDetailDTO;


	public interface UserRegistrationDetailService {
		
		Boolean saveRegistrationDetails(UserRegistrationDetailDTO userRegistrationDetailDto);
		UserRegistrationDetailDTO updateRegistrationDetails(UserRegistrationDetailDTO userRegistrationDetailDto);
		List<UserRegistrationDetailDTO> getAllUserRegistrationDetails();
		UserRegistrationDetailDTO getUserRegistrationDetail(String regUserId);
		UserRegistrationDetailDTO saveOrUpdate(UserRegistrationDetailDTO userRegistrationDetailDto);
		UserRegistrationDetailDTO resendOtp(String registrationUserId);
		UserRegistrationDetailDTO getUserDetailsByUserId(String registrationUserId);

		void updateOTPForUserPresent(UserRegistrationDetailDTO userDTO);
		
	}

	

