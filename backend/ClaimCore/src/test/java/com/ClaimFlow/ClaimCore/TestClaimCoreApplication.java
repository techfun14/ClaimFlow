package com.ClaimFlow.ClaimCore;

import org.springframework.boot.SpringApplication;

public class TestClaimCoreApplication {

	public static void main(String[] args) {
		SpringApplication.from(ClaimCoreApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
