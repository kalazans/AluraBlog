package com.alura_blog.api.blog.service;

import com.alura_blog.api.blog.dto.requisicao.CursoDTO;
import com.alura_blog.api.blog.model.Curso;
import com.alura_blog.api.blog.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CursoService {
    @Autowired
    private CursoRepository cursoRepository;

    public void criarCurso(CursoDTO cursoDTO){
        Curso curso = new Curso(cursoDTO);
        this.cursoRepository.save(curso);
    }
    public Optional<Curso> acharCursoPorId(Long id){
        return this.cursoRepository.findById(id);
    }
}
