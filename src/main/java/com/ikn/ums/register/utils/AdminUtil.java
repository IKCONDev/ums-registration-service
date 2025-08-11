package com.ikn.ums.register.utils;

import java.security.SecureRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.ikn.ums.register.service.AppConfigService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class AdminUtil {

    @Autowired
    private BCryptPasswordEncoder encoder;
    
    @Autowired
    private AppConfigService appConfigService;
    
    private static final int OTP_LENGTH = 6;

    // Generate a random OTP	
    public String generateOtp() {
        log.info("AdminUtil.generateOtp() - Generating OTP");

        try {
            SecureRandom secureRandom = SecureRandom.getInstanceStrong();
            int otp = secureRandom.nextInt((int) Math.pow(10, OTP_LENGTH)); // Generate OTP of defined length
            return String.format("%0" + OTP_LENGTH + "d", otp).trim(); // Ensure zero-padded
        } catch (Exception e) {
            log.error("Error generating OTP: {}", e.getMessage(), e);
            return null;
        }
    }
    
    // Hash the generated OTP
    public String generateHashOtp(String otp) {
        log.info("AdminUtil.generateHashOtp() - Hashing OTP");

        try {
            return encoder.encode(otp); // Hash using BCrypt
        } catch (Exception e) {
            log.error("Error hashing OTP: {}", e.getMessage(), e);
            return null;
        }
    }
 
    // Validate the input OTP against the stored hashed OTP
    public boolean validateOtp(String hashedOtp, String inputOtp) {
    	log.info("AdminUtil.validateOtp() - Validating OTP");

    	boolean isOtpValidationEnabled = appConfigService.isOtpValidationEnabled();
    	
        // Check if OTP validation is enabled
        if (!isOtpValidationEnabled) {
            log.info("OTP validation is disabled for testing purposes.");
            return true; // Always return true for testing
        }

        if (inputOtp == null || inputOtp.isEmpty()) {
            log.warn("Input OTP is null or empty");
            return false;
        }
        try {
            return encoder.matches(inputOtp, hashedOtp); // Compare user input with hashed OTP
        } catch (Exception e) {
            log.error("Error validating OTP: {}", e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * Retrieves an environment variable's value.
     * Logs a warning if the variable is missing or empty and throws an exception.
     *
     * @param varName The name of the environment variable to fetch.
     * @return The value of the environment variable.
     * @throws IllegalStateException if the environment variable is missing or empty.
     */
    public static String getEnvVariable(String varName) {
    	
    	log.info("Request received for getting the environment variable : varName : " + varName);
    	
        String value = System.getenv(varName);
        if (value == null || value.trim().isEmpty()) {
        	log.info("Missing required environment variable: " + varName);
            throw new IllegalStateException("Missing required environment variable: " + varName);
        }
        log.info("Successfully retrieved environment variable. " );
        return value;
    }

    
    
/**
    // Validate the input OTP against the stored hashed OTP
    public boolean validateOtp(String hashedOtp, String inputOtp) {
        log.info("AdminUtil.validateOtp() - Validating OTP");

        if (inputOtp == null || inputOtp.isEmpty()) {
            log.warn("Input OTP is null or empty");
            return false;
        }
        try {
            return encoder.matches(inputOtp, hashedOtp); // Compare user input with hashed OTP
        } catch (Exception e) {
            log.error("Error validating OTP: {}", e.getMessage(), e);
            return false;
        }
    }
 */
    
 /* commenting below code to write above new code
 
    // Generate a random OTP
    public String generateOtp() {
    	
        SecureRandom secureRandom = new SecureRandom();
        int otp = secureRandom.nextInt(999999); // Generate a 6-digit number
        return String.format("%06d", otp).trim(); // Ensure it is zero-padded
    }

    // Hash the generated OTP
    public String generateHashOtp(String otp) {
    	
    	String hashOTP = null;
    	
    	try {
    		hashOTP = encoder.encode(otp); // Hash using BCrypt
    		
    	}catch (Exception e) {
    		e.printStackTrace();
    	}
    	return hashOTP;
    }

    // Validate the input OTP against the stored hashed OTP
    public boolean validateOtp(String hashedOtp, String inputOtp) {
        return encoder.matches(inputOtp, hashedOtp); // Compare user input with the hashed OTP
    }
*/
//	private String generateOtp() {
//		SecureRandom secureRandom = new SecureRandom();
//	    int otp = secureRandom.nextInt((int) Math.pow(10, AdminConstants.OTP_LENGTH));
//	    return String.format("%0" + AdminConstants.OTP_LENGTH + "d", otp); // Pad with leading zeros if needed
//	}
//	
//	public String generateHashedOtp() {
//		
//		String otp = generateOtp();
//		String hashedOtp = encoder.encode(otp);
//		
//		return hashedOtp;
//	}
//	
//	public String validateOtp(String userId, String inputOtp) {
//		SecureRandom secureRandom = new SecureRandom();
//	    int otp = secureRandom.nextInt((int) Math.pow(10, AdminConstants.OTP_LENGTH));
//	    return String.format("%0" + AdminConstants.OTP_LENGTH + "d", otp); // Pad with leading zeros if needed
//	}
    public static String toTitleCase(String input) {
		if (input==null || "".equalsIgnoreCase(input)) return "";
		input = input.toLowerCase();
		StringBuilder titleCase = new StringBuilder();
	    boolean nextTitleCase = true;
	    for (char c : input.toCharArray()) {
	        if (Character.isSpaceChar(c)) {
	            nextTitleCase = true;
	        } else if (nextTitleCase) {
	            c = Character.toTitleCase(c);
	            nextTitleCase = false;
	        }
	        titleCase.append(c);
	    }
	    return titleCase.toString();
	}
}
