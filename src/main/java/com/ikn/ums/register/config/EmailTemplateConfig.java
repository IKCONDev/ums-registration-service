package com.ikn.ums.register.config;


	import java.io.IOException;
	import java.text.MessageFormat;
	import java.util.Properties;

	import org.springframework.context.annotation.Configuration;
	import org.springframework.core.io.ClassPathResource;
	import org.springframework.core.io.support.PropertiesLoaderUtils;
	import org.springframework.stereotype.Component;

import com.ikn.ums.register.exception.ErrorCodeMessages;
import com.ikn.ums.register.exception.PropertiesFileNotLoadedException;

import lombok.extern.slf4j.Slf4j;

	@Slf4j
	@Configuration
	@Component
	public class EmailTemplateConfig {

	    private final Properties emailTemplates;

	    public EmailTemplateConfig() {
	    	Properties tempProperties = null;
	        try {
	            // Load the properties file
	            tempProperties = PropertiesLoaderUtils.loadProperties(new ClassPathResource("email-templates.properties"));
	        } catch (IOException e) {
	            log.error("Failed to load email templates from email-templates.properties", e.getMessage(),e);
	            // Rethrow or handle the exception as necessary
	            throw new PropertiesFileNotLoadedException(ErrorCodeMessages.PROPERTIES_FILE_NOT_LOADED_EXP_CODE,
	            		ErrorCodeMessages.PROPERTIES_FILE_NOT_LOADED_EXP_MSG);
	        }
	        this.emailTemplates = tempProperties;
	    }

	    /**
	     * Get the email template and replace placeholders dynamically.
	     *
	     * @param key  The property key.
	     * @param args Values to replace placeholders.
	     * @return Formatted email template.
	     */
	    public String getTemplate(String key, Object... args) {
	        String template = emailTemplates.getProperty(key);
	        if (template == null) {
	        	log.warn("No template found for key: {}", key);  // Log a warning for missing templates
	            throw new IllegalArgumentException("No template found for key: " + key);
	        }
	        log.debug("Retrieved template for key: {}", key); 
	        return MessageFormat.format(template, args); // Replaces placeholders like {0}, {1}, etc.
	    }
		
		
	}


