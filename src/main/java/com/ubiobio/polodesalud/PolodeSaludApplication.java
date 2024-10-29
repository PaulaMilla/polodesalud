package com.ubiobio.polodesalud;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PolodeSaludApplication {

	private static final Logger log = LoggerFactory.getLogger(PolodeSaludApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(PolodeSaludApplication.class, args);
	}

}