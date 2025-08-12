package com.example.fairrandomsessionservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example.fairrandomsessionservice")
@EnableAutoConfiguration
public class FairRandomSessionServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(FairRandomSessionServiceApplication.class, args);
	}

}
