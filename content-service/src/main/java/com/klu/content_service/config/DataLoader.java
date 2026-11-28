package com.klu.content_service.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.klu.content_service.entity.Content;
import com.klu.content_service.repository.ContentRepository;

@Configuration
public class DataLoader {

	@Bean
	CommandLineRunner loadData(ContentRepository repository) {

		return args -> {

			repository.save(new Content("Digital Knowledge Management", "BOOK", "Dr. Sharma"));

			repository.save(new Content("Artificial Intelligence Research", "JOURNAL", "Dr. Rao"));

			repository.save(new Content("Cloud Computing Fundamentals", "RESEARCH", "Dr. Kumar"));
		};
	}
}