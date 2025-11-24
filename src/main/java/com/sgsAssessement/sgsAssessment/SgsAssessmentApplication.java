package com.sgsAssessement.sgsAssessment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@ComponentScan("com.sgsAssessement.sgsAssessment")
@EnableAsync
@EntityScan(basePackages = "com.sgsAssessement.sgsAssessment.model")
@EnableJpaRepositories(basePackages = "com.sgsAssessement.sgsAssessment.repository")
public class SgsAssessmentApplication {

	public static void main(String[] args) {
		SpringApplication.run(SgsAssessmentApplication.class, args);
	}

}
