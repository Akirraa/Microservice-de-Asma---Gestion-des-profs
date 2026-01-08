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
                    new Professeur("Hajeri", "Abderrahmen", "hajeri@example.com", "Intelligence Artificielle"),
                    new Professeur("Gharbi", "Zied", "zied@example.com", "Reseaux"),
                    new Professeur("Hammami", "Mohamed", "hammami@example.com", "Base de données")).forEach(repo::save);

            repo.findAll().forEach(System.out::println);
        };
    }
}
