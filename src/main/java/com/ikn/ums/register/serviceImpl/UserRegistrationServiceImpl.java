package com.ikn.ums.register.serviceImpl;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.ikn.ums.register.dto.UserRegistrationDetailDTO;
import com.ikn.ums.register.entity.UserRegistrationDetail;
import com.ikn.ums.register.exception.EmailSendException;
import com.ikn.ums.register.exception.ErrorCodeMessages;
import com.ikn.ums.register.repository.UserRegistrationDetailRepository;
import com.ikn.ums.register.service.EmailService;
import com.ikn.ums.register.service.UserRegistrationDetailService;
import com.ikn.ums.register.utils.AdminConstants;
import com.ikn.ums.register.utils.AdminUtil;


import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

	@Slf4j
	@Service
	public class UserRegistrationServiceImpl implements UserRegistrationDetailService {
	
		@Autowired
		private UserRegistrationDetailRepository repo;
		
		@Autowired
		private ModelMapper mapper;
		
		@Autowired
		private JavaMailSender mailSender;

		@Autowired
		private EmailService emailService;

		@Autowired
		private AdminUtil adminUtil;
		
		@Transactional
		@Override
		public Boolean saveRegistrationDetails(UserRegistrationDetailDTO userRegistrationDetailDto) {
         log.info("UserRegistrationDetailServiceImpl.saveRegistrationDetails() ENTERED");
		
		UserRegistrationDetail detail = mapper.map(userRegistrationDetailDto, UserRegistrationDetail.class);
		
		UserRegistrationDetailDTO isUserDetailExist = getUserRegistrationDetail(userRegistrationDetailDto.getRegistrationUserId());
		if(isUserDetailExist != null) {
		 if(userRegistrationDetailDto.getRegistrationUserId()
				.equalsIgnoreCase(isUserDetailExist.getRegistrationUserId())) {
			return false;
		 }
		//Integer otp = generateOtp();
			String plainOtp = adminUtil.generateOtp();
			String hashedOtp = adminUtil.generateHashOtp(plainOtp);
			
			//setting hashed OTP
			detail.setRegistrationOtp(hashedOtp);
			detail.setOtpExpiryTime(LocalDateTime.now().plusSeconds(AdminConstants.OTP_EXPIRY_SECONDS));
			UserRegistrationDetail savedDetail = repo.save(detail);
			UserRegistrationDetailDTO savedDetailDTO = mapper.map(savedDetail, UserRegistrationDetailDTO.class);
		
			//send email with otp for registration
			savedDetailDTO.setRegistrationOtp(plainOtp);
			emailService.sendRngtRegistrationOtp(savedDetailDTO);
		}
			return true;
		 
		}

		@Transactional //Need to use this Transactional when the database operations are happening. TODO: Check this once
		@Override
		public UserRegistrationDetailDTO updateRegistrationDetails(
				UserRegistrationDetailDTO userRegistrationDetailDto) {
			UserRegistrationDetail detail = mapper.map(userRegistrationDetailDto, UserRegistrationDetail.class);
			UserRegistrationDetail updatedDetail = repo.save(detail);
			UserRegistrationDetailDTO updatedDetailDTO = mapper.map(updatedDetail, UserRegistrationDetailDTO.class);
			return updatedDetailDTO;
		}

		//TODO: Implement the Try-Catch block for all the layers in the service 
		
		@Override
		public List<UserRegistrationDetailDTO> getAllUserRegistrationDetails() {
			List<UserRegistrationDetail> detailList = repo.findAll();
			List<UserRegistrationDetailDTO> detailDtoList = detailList.stream().map(entity -> mapper.map(entity, UserRegistrationDetailDTO.class))
			.collect(Collectors.toList());
			return detailDtoList;
		}
	
		
		@Override
		public UserRegistrationDetailDTO getUserRegistrationDetail(String regUserId) {
			UserRegistrationDetail detail = repo.findByRegistrationUserId(regUserId);
			UserRegistrationDetailDTO detailDTO = null;
			if(detail != null) {
				detailDTO = mapper.map(detail, UserRegistrationDetailDTO.class);
				return detailDTO;
			}
			return null;
		}

		@Override
		public UserRegistrationDetailDTO saveOrUpdate(UserRegistrationDetailDTO userRegistrationDetailDto) {
			if(userRegistrationDetailDto.getId() < 1) {
				
			}
			return null;
		}

		@Override
		public UserRegistrationDetailDTO resendOtp(String registrationUserId) {
			  // Find user registration details by registrationUserId (assuming it's the email)
		    UserRegistrationDetail userDetail = repo.findByRegistrationUserId(registrationUserId);

		    UserRegistrationDetailDTO response = new UserRegistrationDetailDTO();

		    if (userDetail != null) {
		        // Generate a new OTP using the provided method
		        String newOtp = adminUtil.generateOtp();
		        log.info("the resend otp is"+ newOtp);
		        String hashedOtp = adminUtil.generateHashOtp(newOtp);

		        // Update the hashed OTP and expiry time in the database
		        LocalDateTime otpExpiryTime = LocalDateTime.now().plusMinutes(5);
		        userDetail.setRegistrationOtp(hashedOtp);
		        userDetail.setOtpExpiryTime(otpExpiryTime);
		        repo.save(userDetail);

		        log.info("New OTP generated: {}", newOtp);

		        // Set the DTO fields
		        response.setRegistrationUserId(userDetail.getRegistrationUserId());
		        response.setRegistrationOtp(newOtp); // Send the *unhashed* OTP in the response
		        response.setIsRegistrationSuccess(true); // Indicating OTP sent successfully
		        response.setOtpExpiryTime(otpExpiryTime);

		        // Send OTP via email
		        try {
		            log.info("Sending Resending the Registration OTP to user registrant.");
		            emailService.sendRgntRegistrationOtpResend(response); // Send the *unhashed* OTP
		        } catch (MailException e) {
		            log.error("Exception occurred while sending email: {}", e.getMessage(), e);
		            throw new EmailSendException(ErrorCodeMessages.EMAIL_RE_SEND_OTP_EXP_CODE, ErrorCodeMessages.EMAIL_RE_SEND_OTP_EXP_MSG);
		        }

		    } else {
		        // If user doesn't exist, set failure status in the DTO
		        response.setIsRegistrationSuccess(false); // OTP not sent
		        response.setRegistrationUserId(registrationUserId);
		        response.setRegistrationOtp(null); // No OTP generated
		        response.setOtpExpiryTime(null);
		    }

		    return response;
		

		}
		 private void sendOtpEmail(String email, String newOtp) {
			   try {
				   SimpleMailMessage message = new SimpleMailMessage();
			        message.setTo(email);
			        message.setSubject("Your OTP Code");
			        message.setText("Your OTP code is: " + newOtp);
			        mailSender.send(message);
			   }catch(MailException ex) {
				   throw  ex;
			   }
		      
		 }
		
		@Override
		public UserRegistrationDetailDTO getUserDetailsByUserId(String registrationUserId) {
			log.info("UserRegistrationDetailServiceImpl.getUserDetailsByUserId() ENTERED");
	    	
	        // Retrieve user registration details by registrationUserId
	        UserRegistrationDetail userRegDetail = repo.findByRegistrationUserId(registrationUserId);
	        
	        if (userRegDetail != null) {
	            // If user exists, map to DTO
	            return mapper.map(userRegDetail, UserRegistrationDetailDTO.class);
	        }
	        
	        // Return null if user doesn't exist
	        return null;
	    }
	
		@Override
		public void updateOTPForUserPresent(UserRegistrationDetailDTO userDTO) {
			log.info("UserRegistrationDetailServiceImpl.updateOTPForUserPresent() ENTERED ");
			try {
				
				String plainOtp = adminUtil.generateOtp();
				String hashedOtp = adminUtil.generateHashOtp(plainOtp);
			//	String updatedOTP = adminUtil.generateOtp();
				
				userDTO.setRegistrationOtp(hashedOtp);
				userDTO.setOtpExpiryTime(LocalDateTime.now().plusSeconds(AdminConstants.OTP_EXPIRY_SECONDS));
				
				UserRegistrationDetail detail = mapper.map(userDTO, UserRegistrationDetail.class);
				repo.save(detail);
				userDTO.setRegistrationOtp(plainOtp);
				
				log.info("before sending registrant registraiton otp : sendRngtRegistrationOtp() calling....");
				emailService.sendRngtRegistrationOtp(userDTO);
				log.info("after sending registrant registraiton otp : sendRngtRegistrationOtp() executed....");
			}catch (Exception e) {
				log.info("updateOTPForUserPresent failed its execution...." , e.getMessage(), e);
				throw new EmailSendException(ErrorCodeMessages.UPDATE_OTP_FOR_USER_PRESENT_CODE, 
						ErrorCodeMessages.UPDATE_OTP_FOR_USER_PRESENT_MSG);
			}
			
		}
		}
	

