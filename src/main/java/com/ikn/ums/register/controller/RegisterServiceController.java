package com.ikn.ums.register.controller;

import java.time.LocalDateTime;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.PathVariable;
	import org.springframework.web.bind.annotation.PostMapping;
	import org.springframework.web.bind.annotation.PutMapping;
	import org.springframework.web.bind.annotation.RequestBody;
	import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.RestController;

import com.ikn.ums.register.dto.UserRegistrationDetailDTO;
import com.ikn.ums.register.exception.ControllerException;
import com.ikn.ums.register.exception.ErrorCodeMessages;
import com.ikn.ums.register.exception.ObjectIsNullException;
import com.ikn.ums.register.service.UserRegistrationDetailService;
import com.ikn.ums.register.utils.AdminUtil;

import lombok.extern.slf4j.Slf4j;

	@Slf4j
	@RestController
	@RequestMapping("/user/registerDetail")

public class RegisterServiceController {
		
		@Autowired
		private UserRegistrationDetailService userRegDetailService;
		
		@Autowired
		private AdminUtil adminUtils;
		
		@PostMapping("/save")
		public ResponseEntity<Boolean> saveUserRegistrationDetail(
				@RequestBody UserRegistrationDetailDTO userRegistrationDetailDto){
			
			log.info("Entering saveUserRegistrationDetail with payload: {}", userRegistrationDetailDto);
			
			try {
				Boolean isRegistered = userRegDetailService.saveRegistrationDetails(userRegistrationDetailDto);
				log.info("User registration successful for: {}", userRegistrationDetailDto.getRegistrationUserId());
				return new ResponseEntity<>(isRegistered, HttpStatus.CREATED);
			}catch (Exception ex) {
		        // Generic exception handler for unexpected errors
		        log.error("An unexpected error occurred in UserRegistrationDetailController while creating role: {}", ex.getMessage(), ex);
		        throw new ControllerException(ErrorCodeMessages.USR_REG_CONTROLLER_EXP_CODE,
						ErrorCodeMessages.USR_REG_CONTROLLER_EXP_MSG);
			}
		}
		
		@PutMapping("/update")
		public ResponseEntity<UserRegistrationDetailDTO> updateUserRegistrationDetail(
				@RequestBody UserRegistrationDetailDTO userRegistrationDetailDto){
			
			log.info("Entering updateUserRegistrationDetail with payload: {}", userRegistrationDetailDto);
			
			try {
				log.info("User registration successful for: {}", userRegistrationDetailDto.getRegistrationUserId());
				UserRegistrationDetailDTO updatedDetails = userRegDetailService
						.updateRegistrationDetails(userRegistrationDetailDto);
				return new ResponseEntity<>(updatedDetails, HttpStatus.PARTIAL_CONTENT);
			}catch (Exception ex) {
		        // Generic exception handler for unexpected errors
		        log.error("An unexpected error occurred in UserRegistrationDetailController while creating role: {}", ex.getMessage(), ex);
		        throw new ControllerException(ErrorCodeMessages.USR_REG_CONTROLLER_EXP_CODE,
						ErrorCodeMessages.USR_REG_CONTROLLER_EXP_MSG);
			}
		}
		
		@GetMapping("/get/{regUserId}/{otp}")
		public ResponseEntity<Boolean> getUserRegistrationDetail(
		        @PathVariable String regUserId, @PathVariable String otp) {
		  
			log.info("Entering getUserRegistrationDetail with regUserId: {}", regUserId);
			Boolean isOtpMatched = false;
		    
			try {
				// Fetch user registration details from the service
			    UserRegistrationDetailDTO details = userRegDetailService.getUserRegistrationDetail(regUserId);
			    
			    // Check if the details are null (user not found)
			    if (details == null) {
			    	log.info("UserController().saveUser() user object is null.");
			    	throw new ObjectIsNullException(ErrorCodeMessages.USR_REG_ENTITY_IS_NULL_EXP_CODE,
							ErrorCodeMessages.USR_REG_ENTITY_IS_NULL_EXP_MSG);
			    }
			    
			    // Retrieve the OTP and timestamp of OTP generation
			    String storedOtp = details.getRegistrationOtp();
			    
			    LocalDateTime otpExpiry = details.getOtpExpiryTime(); // Assuming this is stored in your UserRegistrationDetailDto
			    
			    // Check if the OTP is expired
			    if (otpExpiry != null && otpExpiry.isBefore(LocalDateTime.now())) { // Example: OTP expires in 5 minutes
			        return new ResponseEntity<Boolean>(false, HttpStatus.UNAUTHORIZED); // OTP expired
			    }
			    // Check if the entered OTP matches the stored OTP
			    if (storedOtp != null) {
			    	isOtpMatched=  adminUtils.validateOtp(storedOtp, otp);
			    	return new ResponseEntity<Boolean>(isOtpMatched, HttpStatus.OK);
			    }
			    return new ResponseEntity<Boolean>(isOtpMatched, HttpStatus.OK);
			} catch (ObjectIsNullException ex) {
	            log.error("User not found for regUserId: {}", regUserId, ex);
	            throw ex;
	        }catch (Exception ex) {
	            log.error("Unexpected error occurred in getUserRegistrationDetail: {}", ex.getMessage(), ex);
	            throw new ControllerException(ErrorCodeMessages.USR_REG_CONTROLLER_EXP_CODE,
	                    ErrorCodeMessages.USR_REG_CONTROLLER_EXP_MSG);
	        }
		    
		}

		@GetMapping("/resend/{registrationUserId}")
		public ResponseEntity<UserRegistrationDetailDTO> resendOtp(@PathVariable String registrationUserId) {
		    log.info("Entering resendOtp with registrationUserId: {}", registrationUserId);

		    try {
		        // Call the service to resend the OTP
		        UserRegistrationDetailDTO response = userRegDetailService.resendOtp(registrationUserId);

		        if (response != null) {
		            log.info("OTP resent successfully for registrationUserId: {}", registrationUserId);
		            return ResponseEntity.ok(response); // 200 OK
		        } else {
		            log.warn("User not found for registrationUserId: {}", registrationUserId);
		            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // 404 Not Found
		        }
		    } catch (Exception ex) {
		        log.error("Error occurred while resending OTP for registrationUserId: {}", registrationUserId, ex);
		        throw new ControllerException(ErrorCodeMessages.USR_REG_CONTROLLER_EXP_CODE,
		                ErrorCodeMessages.USR_REG_CONTROLLER_EXP_MSG);
		    }
		}
		
		@GetMapping("/getOTPForExistingOrNewUser/{registrationUserId}")
		public ResponseEntity<UserRegistrationDetailDTO> checkUserExistsFromUserRegtr(@PathVariable("registrationUserId") String registrationUserId) {
		
			log.info("Entering checkUserExistsFromUserRegtr with registrationUserId: {}", registrationUserId);
			UserRegistrationDetailDTO userDTO = null; // Declare the userDTO outside the try block
			
		    try {
		    	log.info("UserRegistrationDetailController.checkUserExistsFromUserRegtr() ENTERED");
		        // Fetch user details based on the registrationUserId
		        userDTO = userRegDetailService.getUserDetailsByUserId(registrationUserId);
		        
		        //If user is present in user registration, updating otp or saving user with new otp
		        if (userDTO != null) {
		        	log.info("User found for registrationUserId: {}. Updating OTP for the existing user.", registrationUserId);
		        	userRegDetailService.updateOTPForUserPresent(userDTO);
		        }else {
		        	log.info("User not found for registrationUserId: {}. Creating a new user and saving details.", registrationUserId);
		        	userDTO = new UserRegistrationDetailDTO();
		        	userDTO.setRegistrationUserId(registrationUserId);
		        	//build the details for saving the user registration
		        	saveUserRegistrationDetail(userDTO);
		        }
		        log.info("Returning user details for registrationUserId: {}", registrationUserId);
	            return ResponseEntity.ok(userDTO);  // Return the user details if successful
		       
		    } catch (Exception e) {
		    	log.error("An error occurred while processing registrationUserId: {}. Error: {}", registrationUserId, e.getMessage(), e);
		        throw new ControllerException(ErrorCodeMessages.USR_REG_CONTROLLER_EXP_CODE,
		                ErrorCodeMessages.USR_REG_CONTROLLER_EXP_MSG);
		    }
		}

		
	}

