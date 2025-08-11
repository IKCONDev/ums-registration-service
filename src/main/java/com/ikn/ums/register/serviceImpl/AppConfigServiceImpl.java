package com.ikn.ums.register.serviceImpl;

	
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import com.ikn.ums.register.entity.AppConfig;
import com.ikn.ums.register.repository.AppConfigRepository;
import com.ikn.ums.register.service.AppConfigService;

	

	@Service
	public class AppConfigServiceImpl implements AppConfigService{

		   private final AppConfigRepository appConfigRepository;

		    @Autowired
		    public AppConfigServiceImpl(AppConfigRepository appConfigRepository) {
		        this.appConfigRepository = appConfigRepository;
		    }

		    @Override
		    public boolean isOtpValidationEnabled() {
		        // Fetch the configuration from the database by key
		        AppConfig appConfig = appConfigRepository.findByConfigKey("otp_validation_enabled");
		        // Check if the configuration exists and return its value (default to false if not set)
		        return appConfig != null && Boolean.parseBoolean(appConfig.getConfigValue());
		    }

			@Override
			public String getAppNmae() {
				AppConfig appConfig=appConfigRepository.findByConfigKey("app_name");
				return (appConfig != null && ObjectUtils.isNotEmpty(appConfig.getConfigValue())) ? appConfig.getConfigValue() : StringUtils.EMPTY;
			}

			@Override
			public String getAppEmail() {
				AppConfig appConfig=appConfigRepository.findByConfigKey("app_email");
				return (appConfig != null && ObjectUtils.isNotEmpty(appConfig.getConfigValue())) ? appConfig.getConfigValue() : StringUtils.EMPTY;
			}
	}
