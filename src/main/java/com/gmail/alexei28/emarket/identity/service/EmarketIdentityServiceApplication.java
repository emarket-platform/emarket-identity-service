package com.gmail.alexei28.emarket.identity.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class EmarketIdentityServiceApplication {
	private static final Logger logger = LoggerFactory.getLogger(EmarketIdentityServiceApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(EmarketIdentityServiceApplication.class, args);

		logger.info(
				"""
        
                ===== Application started successfully! =====
                Java version: {} | Java vendor: {}
                """,
				System.getProperty("java.version"),
				System.getProperty("java.vendor"));
	}

}
