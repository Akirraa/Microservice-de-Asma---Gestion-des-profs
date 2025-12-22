package com.example.gestionprof;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.stream.Stream;

@SpringBootApplication
public class GestionProfApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionProfApplication.class, args);
    }

    @Bean
    ApplicationRunner start(ProfesseurRepo repo) {
        return args -> {
            Stream.of(
                    new Professeur("Kahlaoui", "Rayane", "rayane@example.com", "Informatique"),
                    new Professeur("Belhiba", "Asma", "asma@example.com", "Mathematiques"),
                    new Professeur("Manai", "Med Aziz", "medaziz@example.com", "Physique")).forEach(repo::save);

            repo.findAll().forEach(System.out::println);
        };
    }
}
