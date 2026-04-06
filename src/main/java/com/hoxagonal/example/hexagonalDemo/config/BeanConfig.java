package com.hoxagonal.example.hexagonalDemo.config;

import com.hoxagonal.example.hexagonalDemo.application.service.PersonService;
import com.hoxagonal.example.hexagonalDemo.domain.ports.in.PersonUseCase;
import com.hoxagonal.example.hexagonalDemo.domain.ports.out.PersonRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    PersonUseCase personUseCase(
            PersonRepositoryPort repositoryPort
    ) {
        return new PersonService(repositoryPort);
    }

}