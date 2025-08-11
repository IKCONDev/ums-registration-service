package com.ikn.ums.register;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class UMSUserRegistrationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(UMSUserRegistrationServiceApplication.class, args);
    }

    /** Password encoder bean using BCrypt for security */
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Load-balanced RestTemplate bean.
     * Use @LoadBalanced when integrating with service discovery (e.g., Eureka).
     * This enables resolving service names rather than hard-coded URLs. :contentReference[oaicite:0]{index=0}
     */
    @LoadBalanced
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    /**
     * ModelMapper bean with STRICT matching strategy.
     * This strategy ensures precise field-to-field mapping and prevents ambiguous or loose matches. :contentReference[oaicite:1]{index=1}
     */
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();
        mapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
        return mapper;
    }
    @Bean
    public JavaMailSender javaMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        return mailSender;
    }
}
