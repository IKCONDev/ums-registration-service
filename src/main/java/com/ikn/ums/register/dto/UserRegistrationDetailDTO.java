package com.ikn.ums.register.dto;
import java.time.LocalDateTime;

	import lombok.AllArgsConstructor;
	import lombok.Getter;
	import lombok.NoArgsConstructor;
	import lombok.Setter;

	@Getter
	@Setter
	@AllArgsConstructor
	@NoArgsConstructor
	public class UserRegistrationDetailDTO {
		
		private Long id;
		private String registrationUserId;
		private String registrationOtp;
		private Boolean isRegistrationSuccess;
		private LocalDateTime otpExpiryTime;

}
