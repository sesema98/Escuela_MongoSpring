package com.serva.lab09.services;

import com.serva.lab09.models.documents.Curso;

import java.util.List;

public interface CursoService {

    public List<Curso> listar();
    public void grabar(Curso curso);
    public Curso buscar(String id);
    public void eliminar(String id);
}
