package com.safefeed.content;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class SafeFeedApplication {

	public static void main(String[] args) {
		SpringApplication.run(SafeFeedApplication.class, args);
	}

}
