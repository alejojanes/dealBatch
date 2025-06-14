package com.sumiprint.dealbatch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DealbatchApplication {

	public static void main(String[] args) {
		SpringApplication.run(DealbatchApplication.class, args);
	}

}
