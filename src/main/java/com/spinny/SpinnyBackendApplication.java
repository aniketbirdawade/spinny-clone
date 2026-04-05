package com.spinny;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpinnyBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpinnyBackendApplication.class, args);
		
		System.out.println("App Started...");
	}

}
