package com.serva.lab09.services;

import com.serva.lab09.models.documents.Curso;
import com.serva.lab09.models.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CursoServiceImpl implements CursoService {

    @Autowired
    private CursoRepository repository;

    @Override
    @Transactional(readOnly = true)
    public List<Curso> listar() {
        return (List<Curso>)repository.findAll();
    }

    @Override
    public void grabar(Curso curso) { repository.save(curso); }

    @Override
    @Transactional(readOnly = true)
    public Curso buscar(String id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(String id) {
        repository.deleteById(id);

    }
}
