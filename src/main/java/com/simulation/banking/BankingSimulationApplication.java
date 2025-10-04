package com.simulation.banking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories
@SpringBootApplication
public class BankingSimulationApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankingSimulationApplication.class, args);
	}

}
