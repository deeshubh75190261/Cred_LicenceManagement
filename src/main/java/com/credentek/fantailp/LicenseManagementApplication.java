package com.credentek.fantailp;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;


@SpringBootApplication
public class LicenseManagementApplication extends SpringBootServletInitializer{

	private static final Logger log = LogManager.getLogger(LicenseManagementApplication.class);
	
	public static void main(String[] args) {
		
		SpringApplication.run(LicenseManagementApplication.class, args);
		
		String releaseDate="23 May 2024";
		String releaseVersion="1.6.0";
		
		log.info("*********************************************");
		log.info("License management service start successfully.");
		log.info("releaseDate :"+releaseDate);
		log.info("releaseVersion :"+releaseVersion);
		log.info("*********************************************");
	}
	
	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(LicenseManagementApplication.class);
	}

}
