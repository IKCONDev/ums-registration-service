package com.ikn.ums.register.service;

import com.ikn.ums.register.dto.UserRegistrationDetailDTO;

public interface EmailService {

	void sendRngtRegistrationOtp(UserRegistrationDetailDTO userDto) ;
	void sendRgntRegistrationOtpResend(UserRegistrationDetailDTO userDto) ;
	void sendUserRegistrationWelcomeEmail(UserRegistrationDetailDTO userDto);	
	void sendUserRegistrationNotificationToRegistrar(String registrarAdminUserId);	
	
    // Registrant Login Notifications
    void sendLoginOTPEmail(String userId , String plainOTP);
    void reSendLoginOTPEmail(String userId , String plainOTP);
    
    // Registrant Account Lock
    void sendRegistrantLoginAccountLock(String registrantName);

    // Forgot Password Notifications
    void sendRegistrantForgotPasswordOtp(String registrantName, String otp);
    void sendRegistrantResendForgotPasswordOtp(String registrantName, String otp);

    // Registrant Account Activation and Deactivation
    void sendRegistrantAccountActivationReminder(String registrantName);
    void sendRegistrantAccountDeactivation(String registrantName);
    void sendRegistrantAccountDeactivationInfo(String registrantName, String reason);

    // Officer Creation Notifications
    void sendRegistrantOfficersCreationNotification(String registrantName, String aoName, String aoId, String toName, String toId, String boName, String boId, String loginLink);
    void sendRegistrarOfficersCreationNotification(String registrarName, String registrantName, String aoName, String aoId, String toName, String toId, String boName, String boId, String reviewLink);

    // Officer Account Activation
    void sendOfficerAccountActivationNotification(String officerName, String userId, String role, String loginLink);

    // Organization Documents Rejection
    void sendOrganizationDocumentsRejection(String registrantName, String feedback);

    void sendUnauthorizedLoginAttemptEmail(String userId, String loginAttemptDeviceType, String loginAttemptDeviceIP, 
    		String loginAttemptTime, int remainingAttemptsLeft);
	
}
