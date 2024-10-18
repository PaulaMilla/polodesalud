package com.ubiobio.polodesalud;
import com.ubiobio.polodesalud.model.ClienteSuscrito;
import com.ubiobio.polodesalud.repository.ClienteSuscritoRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PolodeSaludApplication {

	private static final Logger log = LoggerFactory.getLogger(PolodeSaludApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(PolodeSaludApplication.class, args);
	}
//asdjkfhasdjkfasdf
}