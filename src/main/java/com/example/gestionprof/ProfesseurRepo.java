package com.example.gestionprof;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "professeurs")
public interface ProfesseurRepo extends CrudRepository<Professeur, Long> {
}
