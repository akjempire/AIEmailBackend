package com.emailAi.emailAi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.emailAi")
public class EmailAiApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmailAiApplication.class, args);
	}

}
