package com.ikn.ums.register.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.ikn.ums.register.config.EmailTemplateConfig;
import com.ikn.ums.register.dto.UserRegistrationDetailDTO;
import com.ikn.ums.register.exception.EmailSendException;
import com.ikn.ums.register.exception.EmptyInputException;
import com.ikn.ums.register.exception.EntityNotFoundException;
import com.ikn.ums.register.exception.ErrorCodeMessages;
import com.ikn.ums.register.service.AppConfigService;
import com.ikn.ums.register.service.EmailService;
import com.ikn.ums.register.utils.AdminUtil;
import com.ikn.ums.register.utils.EmailUtility;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private EmailUtility emailUtility;

    @Autowired
    private EmailTemplateConfig emailTemplateConfig;
    
    @Autowired 
    AppConfigService appConfigService;

    @Async("emailTaskExecutor")
    @Override
    public void sendRngtRegistrationOtp(UserRegistrationDetailDTO userDto) {
    		         
        log.info("Sending OTP email asynchronously...");
        log.info("Running on thread: {}", Thread.currentThread().getName());

        if (userDto == null || userDto.getRegistrationUserId() == null || userDto.getRegistrationUserId().isEmpty()) {
            log.warn("Invalid user details provided for OTP email.");
            throw new EntityNotFoundException(ErrorCodeMessages.RGNT_USER_ENTITY_IS_NULL_CODE, 
            		ErrorCodeMessages.RGNT_USER_ENTITY_IS_NULL_MSG);
        }
       
        try {
            // Get the email subject and body from the properties file
            String subject = emailTemplateConfig.getTemplate("superadmin.registration.otp.email.subject", AdminUtil.toTitleCase(appConfigService.getAppNmae()));
            String firstName = getFirstNameFromEmail(userDto.getRegistrationUserId());
            String body = emailTemplateConfig.getTemplate("superadmin.registration.otp.email.body", firstName, String.valueOf(userDto.getRegistrationOtp()), 
            		AdminUtil.toTitleCase(appConfigService.getAppNmae()), AdminUtil.toTitleCase(appConfigService.getAppEmail()));
            
            log.debug("OTP email subject and body prepared successfully.");

            // Send the email
            boolean isEmailSent = emailUtility.sendMail(userDto.getRegistrationUserId(), subject, body, false);
            if (!isEmailSent) {
            	log.error("Failed to send OTP email to: "+ userDto.getRegistrationUserId());
                throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE,
            			ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
            }
            log.info("OTP email sent successfully to {}", userDto.getRegistrationUserId());
        } catch (Exception e) {
            log.error("Error while sending OTP email to {}: {}", userDto.getRegistrationUserId(), e.getMessage(), e);
            handleEmailError(userDto.getRegistrationUserId(), e);
            throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
        }
    }
    
    @Async("emailTaskExecutor")
    @Override
    public void sendRgntRegistrationOtpResend(UserRegistrationDetailDTO userDto) {
       
        log.info("Re Sending OTP email asynchronously...");
        log.info("Running on thread: {}", Thread.currentThread().getName());

        if (userDto == null || userDto.getRegistrationUserId() == null || userDto.getRegistrationUserId().isEmpty()) {
            log.warn("Invalid user details provided for Resend OTP email.");
            throw new EntityNotFoundException(ErrorCodeMessages.RGNT_USER_ENTITY_IS_NULL_CODE, 
            		ErrorCodeMessages.RGNT_USER_ENTITY_IS_NULL_MSG);
        }
       
        try {
            String subject = emailTemplateConfig.getTemplate("superadmin.registration.resend.otp.email.subject");
            String firstName = getFirstNameFromEmail(userDto.getRegistrationUserId());
            String body = emailTemplateConfig.getTemplate("superadmin.registration.resend.otp.email.body", firstName, String.valueOf(userDto.getRegistrationOtp()));
            
            log.debug("Resending the OTP email subject and body prepared successfully.");

            // Send the email
            boolean isEmailSent = emailUtility.sendMail(userDto.getRegistrationUserId(), subject, body, false);
            if (!isEmailSent) {
            	log.error("Failed to send OTP email to: "+ userDto.getRegistrationUserId());
                throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE,
            			ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
            }
            log.info("resent OTP email sent successfully to {}", userDto.getRegistrationUserId());
        } catch (Exception e) {
            log.error("Error while re sending OTP email to {}: {}", userDto.getRegistrationUserId(), e.getMessage(), e);
            handleEmailError(userDto.getRegistrationUserId(), e);
            throw new EmailSendException(ErrorCodeMessages.EMAIL_RE_SEND_OTP_EXP_CODE, ErrorCodeMessages.EMAIL_RE_SEND_OTP_EXP_MSG);
        }
    }
    
    /**
     * This method is used to send Registration Welcome Email to the User (Super Admin, AO, TO, BO)
     */
    @Async("emailTaskExecutor")
    @Override
    public void sendUserRegistrationWelcomeEmail(UserRegistrationDetailDTO userDto) {
        log.info("Sending user registration welcome email...");
        log.info("Running on thread: {}", Thread.currentThread().getName());
        try {
            // Get the email subject and body from the properties file
            String subject = emailTemplateConfig.getTemplate("rgntuser.registration.welcome.email.subject");
            String firstName = getFirstNameFromEmail(userDto.getRegistrationUserId() );
            
            String body = emailTemplateConfig.getTemplate("rgntuser.registration.welcome.email.body", userDto.getRegistrationUserId());
            
            log.info("EmailServiceImpl.sendUserRegistrationWelcomeEmail() : body : " + body);

            if (userDto == null || userDto.getRegistrationUserId() == null || userDto.getRegistrationUserId().isEmpty()) {
                log.warn("Invalid user details provided for email.");
                throw new EntityNotFoundException(ErrorCodeMessages.RGNT_USER_ENTITY_IS_NULL_CODE, 
                		ErrorCodeMessages.RGNT_USER_ENTITY_IS_NULL_MSG);
            }
            // Send the email
            boolean isEmailSent = emailUtility.sendMail(userDto.getRegistrationUserId(), subject, body, false);
            if (!isEmailSent) {
            	log.warn("Failed to send email to: " + userDto.getRegistrationUserId());
            	throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE,
            			ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
            }
            log.info("User registration Welcome email sent successfully to {}", userDto.getRegistrationUserId());
        } catch (Exception e) {
        	log.error("Exception occured while sending user registration welcome email.");
            handleEmailError(userDto.getRegistrationUserId(), e);
            throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
        }
    }

    @Async("emailTaskExecutor")
    @Override
	public void sendUserRegistrationNotificationToRegistrar(String registrarAdminUserId) {
		
		log.info("Sending user registration notification email to registrar asynchronously...");
	    log.info("Running on thread: {}", Thread.currentThread().getName());

	    if (registrarAdminUserId == null || registrarAdminUserId.isEmpty()) {
	        log.warn("Invalid registrar admin user ID provided for notification email.");
	        throw new EntityNotFoundException(ErrorCodeMessages.RGNT_USER_ENTITY_IS_NULL_CODE, 
	                ErrorCodeMessages.RGNT_USER_ENTITY_IS_NULL_MSG);
	    }

	    try {
	        // Get email subject and body from properties file
	        String subject = emailTemplateConfig.getTemplate("registrar.registration.notification.email.subject");
	        String body = emailTemplateConfig.getTemplate("registrar.registration.notification.email.body", registrarAdminUserId);

	        log.debug("Registrar notification email subject and body prepared successfully.");

	        // Send the email
	        boolean isEmailSent = emailUtility.sendMail(registrarAdminUserId, subject, body, false);
	        if (!isEmailSent) {
	            log.error("Failed to send registration notification email to registrar: {}", registrarAdminUserId);
	            throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
	        }

	        log.info("User registration notification email sent successfully to registrar: {}", registrarAdminUserId);
	        
	    } catch (Exception e) {
	        log.error("Error while sending registration notification email to registrar {}: {}", registrarAdminUserId, e.getMessage(), e);
	        handleEmailError(registrarAdminUserId, e);
	        throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
	    }
		
	}
    
    @Async("emailTaskExecutor")
    @Override
    public void sendLoginOTPEmail(String userId , String plainOTP) {

    	log.info("Entered method sendLoginOTPEmail(). Sending OTP email asynchronously...");
        log.debug("Here Running on thread: {}", Thread.currentThread().getName());

        if (userId == null || userId.isEmpty()) {
            log.warn("Invalid user details provided for OTP email.");
            throw new EmptyInputException(ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE, 
            		ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE);
        }
       
        try {
            // Get the email subject and body from the properties file
            String subject = emailTemplateConfig.getTemplate("login.otp.email.subject");
            String userName = getFirstNameFromEmail(userId);
            String body = emailTemplateConfig.getTemplate("login.otp.email.body", userName, String.valueOf(plainOTP));
            
            log.info("The OTP email subject and body prepared successfully.");

            // Send the email
            boolean isEmailSent = emailUtility.sendMail(userId, subject, body, false);
            if (!isEmailSent) {
            	log.error("Failed to send OTP email to: "+ userId);
                throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE,
            			ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
            }
            log.info("OTP email sent successfully to {}", userId);
        } catch (Exception e) {
            log.error("Error while sending OTP email to {}: {}", userId, e.getMessage(), e);
            handleEmailError(userId, e);
            throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
        }
    }
    
    @Async("emailTaskExecutor")
    @Override
	public void reSendLoginOTPEmail(String userId, String plainOTP) {
		
    	log.info("Entered method reSendLoginOTPEmail(). Resending OTP email asynchronously...");
        log.debug("Running on thread: {}", Thread.currentThread().getName());

        if (userId == null || userId.isEmpty()) {
            log.warn("Invalid user details provided for OTP email.");
            throw new EmptyInputException(ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE, 
                    ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE);
        }

        try {
            // Get the email subject and body from the properties file
            String subject = emailTemplateConfig.getTemplate("superadmin.registration.resend.otp.email.subject");
            String userName = getFirstNameFromEmail(userId);
            String body = emailTemplateConfig.getTemplate("superadmin.registration.resend.otp.email.body", userName, String.valueOf(plainOTP));
            
            log.debug("Resend OTP email subject and body prepared successfully.");

            // Send the email
            boolean isEmailSent = emailUtility.sendMail(userId, subject, body, false);
            if (!isEmailSent) {
                log.error("Failed to resend OTP email to: {}", userId);
                throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE,
                        ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
            }
            log.info("Resent OTP email successfully to {}", userId);
            
        } catch (Exception e) {
            log.error("Error while resending OTP email to {}: {}", userId, e.getMessage(), e);
            handleEmailError(userId, e);
            throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
        }
		
	}

    @Override
 	public void sendRegistrantLoginAccountLock(String registrantName) {
 		
    	log.info("Entered method sendRegistrantLoginAccountLock(). Sending account lock notification asynchronously...");
        log.debug("Running on thread: {}", Thread.currentThread().getName());

        if (registrantName == null || registrantName.isEmpty()) {
            log.warn("Invalid registrant details provided for account lock email.");
            throw new EmptyInputException(ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE, 
                    ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_MSG);
        }

        try {
            // Get the email subject and body from the properties file
            String subject = emailTemplateConfig.getTemplate("registrant.account.lock.email.subject");
            String body = emailTemplateConfig.getTemplate("registrant.account.lock.email.body", registrantName);

            log.debug("Account lock email subject and body prepared successfully.");

            // Send the email
            boolean isEmailSent = emailUtility.sendMail(registrantName, subject, body, false);
            if (!isEmailSent) {
                log.error("Failed to send account lock email to: {}", registrantName);
                throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE,
                        ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
            }
            log.info("Account lock notification email sent successfully to {}", registrantName);

        } catch (Exception e) {
            log.error("Error while sending account lock email to {}: {}", registrantName, e.getMessage(), e);
            handleEmailError(registrantName, e);
            throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
        }
 		
 	}

     @Async("emailTaskExecutor")
     @Override
 	public void sendRegistrantForgotPasswordOtp(String registrantName, String otp) {
 		
		 log.info("Entered method sendRegistrantForgotPasswordOtp(). Sending Forgot Password OTP email asynchronously...");
		 log.debug("Running on thread: {}", Thread.currentThread().getName());
	
	     if (registrantName == null || registrantName.isEmpty()) {
	         log.warn("Invalid registrant details provided for Forgot Password OTP email.");
	         throw new EmptyInputException(ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE, 
	                ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_MSG);
	     }
	
		 try {
			 // Get the email subject and body from the properties file
		     String subject = emailTemplateConfig.getTemplate("registrant.forgotpassword.otp.email.subject");
		     String body = emailTemplateConfig.getTemplate("registrant.forgotpassword.otp.email.body", registrantName, otp);
	
		     log.debug("Forgot Password OTP email subject and body prepared successfully.");
	
		     // Send the email
		     boolean isEmailSent = emailUtility.sendMail(registrantName, subject, body, false);
		     if (!isEmailSent) {
		    	 log.error("Failed to send Forgot Password OTP email to: {}", registrantName);
		         throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE,
		                    ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
		     }
		     log.info("Forgot Password OTP email sent successfully to {}", registrantName);
	
		  }catch (Exception e) {
		     log.error("Error while sending Forgot Password OTP email to {}: {}", registrantName, e.getMessage(), e);
		     handleEmailError(registrantName, e);
		        throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
		  }
 		
 	}

     @Async("emailTaskExecutor")
     @Override
 	public void sendRegistrantResendForgotPasswordOtp(String registrantName, String plainOTP) {

	    log.info("Entered method sendRegistrantResendForgotPasswordOtp(). Resending Forgot Password OTP email asynchronously...");
	    log.debug("Running on thread: {}", Thread.currentThread().getName());

	    if (registrantName == null || registrantName.isEmpty()) {
	        log.warn("Invalid registrant details provided for Resend Forgot Password OTP email.");
	        throw new EmptyInputException(ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE, 
	                ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_MSG);
	    }

	    try {
	        // Get the email subject and body from the properties file
	        String subject = emailTemplateConfig.getTemplate("registrant.resend.forgotpassword.otp.email.subject");
	        String body = emailTemplateConfig.getTemplate("registrant.resend.forgotpassword.otp.email.body", registrantName, plainOTP);

	        log.debug("Resend Forgot Password OTP email subject and body prepared successfully.");

	        // Send the email
	        boolean isEmailSent = emailUtility.sendMail(registrantName, subject, body, false);
	        if (!isEmailSent) {
	            log.error("Failed to resend Forgot Password OTP email to: {}", registrantName);
	            throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE,
	                    ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
	        }
	        log.info("Resend Forgot Password OTP email sent successfully to {}", registrantName);

	    } catch (Exception e) {
	        log.error("Error while resending Forgot Password OTP email to {}: {}", registrantName, e.getMessage(), e);
	        handleEmailError(registrantName, e);
	        throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
	    }
 		
 	}

     @Async("emailTaskExecutor")
     @Override
     public void sendRegistrantAccountActivationReminder(String registrantName) {
         log.info("Sending Account Activation Reminder email asynchronously...");
         
         if (registrantName == null || registrantName.isEmpty()) {
             throw new EmptyInputException(ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE, 
                     ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_MSG);
         }
         
         try {
             String subject = emailTemplateConfig.getTemplate("registrant.account.activation.reminder.subject");
             String body = emailTemplateConfig.getTemplate("registrant.account.activation.reminder.body", registrantName);

             boolean isEmailSent = emailUtility.sendMail(registrantName, subject, body, false);
             if (!isEmailSent) {
                 throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
             }
             
             log.info("Account Activation Reminder email sent successfully to {}", registrantName);
         } catch (Exception e) {
             handleEmailError(registrantName, e);
             throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
         }
     }

     @Async("emailTaskExecutor")
     @Override
     public void sendRegistrantAccountDeactivation(String registrantName) {
         log.info("Sending Account Deactivation email asynchronously...");

         if (registrantName == null || registrantName.isEmpty()) {
             throw new EmptyInputException(ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE, 
                     ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_MSG);
         }

         try {
             String subject = emailTemplateConfig.getTemplate("registrant.account.deactivation.subject");
             String body = emailTemplateConfig.getTemplate("registrant.account.deactivation.body", registrantName);

             boolean isEmailSent = emailUtility.sendMail(registrantName, subject, body, false);
             if (!isEmailSent) {
                 throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
             }

             log.info("Account Deactivation email sent successfully to {}", registrantName);
         } catch (Exception e) {
             handleEmailError(registrantName, e);
             throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
         }
     }

     @Async("emailTaskExecutor")
     @Override
     public void sendRegistrantAccountDeactivationInfo(String registrantName, String reason) {
         log.info("Sending Account Deactivation Info email asynchronously...");

         if (registrantName == null || registrantName.isEmpty() || reason == null || reason.isEmpty()) {
             throw new EmptyInputException(ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE, 
                     ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_MSG);
         }

         try {
             String subject = emailTemplateConfig.getTemplate("registrant.account.deactivation.info.subject");
             String body = emailTemplateConfig.getTemplate("registrant.account.deactivation.info.body", registrantName, reason);

             boolean isEmailSent = emailUtility.sendMail(registrantName, subject, body, false);
             if (!isEmailSent) {
                 throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
             }

             log.info("Account Deactivation Info email sent successfully to {}", registrantName);
         } catch (Exception e) {
             handleEmailError(registrantName, e);
             throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
         }
     }


 
     @Async("emailTaskExecutor")
     @Override
     public void sendRegistrantOfficersCreationNotification(String registrantName, String aoName, String aoId,
             String toName, String toId, String boName, String boId, String loginLink) {
         log.info("Sending Registrant Officers Creation Notification email asynchronously...");

         if (registrantName == null || registrantName.isEmpty() || loginLink == null || loginLink.isEmpty()) {
             throw new EmptyInputException(ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE, 
                     ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_MSG);
         }

         try {
             String subject = emailTemplateConfig.getTemplate("registrant.officers.creation.subject");
             String body = emailTemplateConfig.getTemplate("registrant.officers.creation.body", 
                     registrantName, aoName, aoId, toName, toId, boName, boId, loginLink);

             boolean isEmailSent = emailUtility.sendMail(registrantName, subject, body, false);
             if (!isEmailSent) {
                 throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
             }

             log.info("Registrant Officers Creation Notification email sent successfully to {}", registrantName);
         } catch (Exception e) {
             handleEmailError(registrantName, e);
             throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
         }
     }

     @Async("emailTaskExecutor")
     @Override
     public void sendRegistrarOfficersCreationNotification(String registrarName, String registrantName, String aoName,
             String aoId, String toName, String toId, String boName, String boId, String reviewLink) {
         log.info("Sending Registrar Officers Creation Notification email asynchronously...");

         if (registrarName == null || registrarName.isEmpty() || registrantName == null || registrantName.isEmpty() || 
             reviewLink == null || reviewLink.isEmpty()) {
             throw new EmptyInputException(ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE, 
                     ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_MSG);
         }

         try {
             String subject = emailTemplateConfig.getTemplate("registrar.officers.creation.subject");
             String body = emailTemplateConfig.getTemplate("registrar.officers.creation.body", 
                     registrarName, registrantName, aoName, aoId, toName, toId, boName, boId, reviewLink);

             boolean isEmailSent = emailUtility.sendMail(registrarName, subject, body, false);
             if (!isEmailSent) {
                 throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
             }

             log.info("Registrar Officers Creation Notification email sent successfully to {}", registrarName);
         } catch (Exception e) {
             handleEmailError(registrarName, e);
             throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
         }
     }

     @Async("emailTaskExecutor")
     @Override
     public void sendOfficerAccountActivationNotification(String officerName, String userId, String role, String loginLink) {
         log.info("Sending Officer Account Activation Notification email asynchronously...");

         if (officerName == null || officerName.isEmpty() || userId == null || userId.isEmpty() || 
             role == null || role.isEmpty() || loginLink == null || loginLink.isEmpty()) {
             throw new EmptyInputException(ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE, 
                     ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_MSG);
         }

         try {
             String subject = emailTemplateConfig.getTemplate("officer.account.activation.subject");
             String body = emailTemplateConfig.getTemplate("officer.account.activation.body", officerName, userId, role, loginLink);

             boolean isEmailSent = emailUtility.sendMail(userId, subject, body, false);
             if (!isEmailSent) {
                 throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
             }

             log.info("Officer Account Activation Notification email sent successfully to {}", userId);
         } catch (Exception e) {
             handleEmailError(userId, e);
             throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
         }
     }

     @Async("emailTaskExecutor")
     @Override
     public void sendOrganizationDocumentsRejection(String registrantName, String feedback) {
         log.info("Sending Organization Documents Rejection email asynchronously...");

         if (registrantName == null || registrantName.isEmpty() || feedback == null || feedback.isEmpty()) {
             throw new EmptyInputException(ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE, 
                     ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_MSG);
         }

         try {
             String subject = emailTemplateConfig.getTemplate("organization.documents.rejection.subject");
             String body = emailTemplateConfig.getTemplate("organization.documents.rejection.body", registrantName, feedback);

             boolean isEmailSent = emailUtility.sendMail(registrantName, subject, body, false);
             if (!isEmailSent) {
                 throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
             }

             log.info("Organization Documents Rejection email sent successfully to {}", registrantName);
         } catch (Exception e) {
             handleEmailError(registrantName, e);
             throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
         }
     }
     
     @Async("emailTaskExecutor")
     @Override
     public void sendUnauthorizedLoginAttemptEmail(String userId, String loginAttemptDeviceType, String loginAttemptDeviceIP, 
      		String loginAttemptTime, int remainingAttemptsLeft) {
         log.info("Sending unauthorized login attempt email asynchronously...");

         if (userId == null || userId.isEmpty()) {
             log.warn("Invalid user ID provided for security alert email.");
             throw new EmptyInputException(ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE,
                     ErrorCodeMessages.EMAIL_SERVICE_USER_ID_IS_NULL_EXP_MSG);
         }

         try {
             // Fetch email subject and body from properties
             String subject = emailTemplateConfig.getTemplate("email.security.alert.subject");
             String body = emailTemplateConfig.getTemplate("email.security.alert.body", loginAttemptDeviceType, loginAttemptDeviceIP, 
            		 		loginAttemptTime, remainingAttemptsLeft);

             log.debug("Unauthorized login attempt email subject and body prepared successfully.");

             // Send the email
             boolean isEmailSent = emailUtility.sendMail(userId, subject, body, false);
             if (!isEmailSent) {
                 log.error("Failed to send unauthorized login attempt email to: {}", userId);
                 throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE,
                         ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
             }
             log.info("Unauthorized login attempt email sent successfully to {}", userId);
         } catch (Exception e) {
             log.error("Error while sending unauthorized login attempt email to {}: {}", userId, e.getMessage(), e);
             handleEmailError(userId, e);
             throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
         }
     }

     private String getFirstNameFromEmail(String userId) {
    	
    	String strfirstName = "";
    	try {
    		log.info("EmailServiceImpl.getFirstNameFromEmail() entered : userId : " + userId);
    		
    		if (userId == null || !userId.contains("@")) {
    			log.info("EmailServiceImpl.getFirstNameFromEmail() - In valid userId and returning default User.");
    			return "User"; // Default fallback
    		}
	
	        // Extract the part before '@'
	        String localPart = userId.split("@")[0];

	        // Extract first name before '.' (if present)	
	        String firstName = localPart.contains(".") ? localPart.split("\\.")[0] : localPart;

	        // Capitalize the first letter
	        strfirstName = firstName.substring(0, 1).toUpperCase() + firstName.substring(1);
	        log.info("EmailServiceImpl.getFirstNameFromEmail() returning first Name of the User : strfirstName : " + strfirstName);
	    	return strfirstName;
	    	
    	}catch (Exception ex) {
    		log.info("EmailServiceImpl.getFirstNameFromEmail() In Exception.");
    		handleEmailError(userId, ex);
    		throw new EmailSendException(ErrorCodeMessages.EMAIL_SEND_EXP_CODE, ErrorCodeMessages.EMAIL_SEND_EXP_MSG);
    	}
    }

    //Standardizing Error Handling
    private void handleEmailError(String email, Exception e) {
        log.error("In EmailServiceImpl.handleEmailError() - Error while sending email to {}: {}", email, e.getMessage(), e);
    }
	
}
