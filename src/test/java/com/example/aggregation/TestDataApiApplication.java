package com.example.aggregation;

import org.springframework.boot.SpringApplication;

public class TestDataApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(DataApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
