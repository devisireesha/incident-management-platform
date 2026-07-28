package com.company.incident;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;

@Configuration
@SpringBootApplication
@EnableCaching
public class IncidentManagementPlatformApplication {

	public static void main(String[] args) {

		SpringApplication.run(IncidentManagementPlatformApplication.class, args);
	}

}
