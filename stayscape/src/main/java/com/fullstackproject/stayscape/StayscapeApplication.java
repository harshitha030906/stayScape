package com.fullstackproject.stayscape;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class StayscapeApplication {

	public static void main(String[] args) {
		SpringApplication.run(StayscapeApplication.class, args);
	}

}
