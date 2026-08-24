package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MobileServiceKafkaApplication {

	public static void main(String[] args) {
		SpringApplication.run(MobileServiceKafkaApplication.class, args);
        System.out.println("Mobile Service Kafka Running.....");
	}

}
