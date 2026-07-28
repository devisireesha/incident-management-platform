package com.company.incident;

import org.springframework.boot.SpringApplication;

public class TestIncidentManagementPlatformApplication {

	public static void main(String[] args) {
		SpringApplication.from(IncidentManagementPlatformApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
