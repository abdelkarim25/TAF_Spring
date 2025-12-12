package com.example.TAF_Spring;

import com.example.TAF_Spring.Entities.Client;
import com.example.TAF_Spring.Repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class TafSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(TafSpringApplication.class, args);
	}

	/*
	pour le test
	@Bean
	CommandLineRunner start(ClientRepository clientRepository) {
		return args -> {
			clientRepository.save(new Client(null, "Karim", "wakrim", 20));
			clientRepository.save(new Client(null, "Omar", "mejtioui", 22));
			clientRepository.save(new Client(null, "zakariya", "farahat", 43));

			clientRepository.findAll().forEach(c -> {
				System.out.println(c.toString());
			});
		};
	}*/
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}
