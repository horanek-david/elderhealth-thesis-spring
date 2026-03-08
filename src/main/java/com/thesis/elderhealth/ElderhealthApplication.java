package com.thesis.elderhealth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class ElderhealthApplication {

	public static void main(String[] args) {
		SpringApplication.run(ElderhealthApplication.class, args);
	}

}
