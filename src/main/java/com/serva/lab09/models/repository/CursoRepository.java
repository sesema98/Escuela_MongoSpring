package com.serva.lab09.models.repository;


import com.serva.lab09.models.documents.Curso;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CursoRepository extends MongoRepository<Curso,String> {
}
