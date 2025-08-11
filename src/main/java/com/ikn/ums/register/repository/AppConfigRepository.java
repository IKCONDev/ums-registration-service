package com.ikn.ums.register.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ikn.ums.register.entity.AppConfig;


@Repository
public interface AppConfigRepository extends JpaRepository<AppConfig, Long> {
	AppConfig findByConfigKey(String configKey);
}
