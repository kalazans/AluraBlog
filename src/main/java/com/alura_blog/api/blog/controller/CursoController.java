package com.alura_blog.api.blog.controller;

import com.alura_blog.api.blog.dto.requisicao.CursoDTO;
import com.alura_blog.api.blog.model.Curso;
import com.alura_blog.api.blog.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/api/curso")
public class CursoController {
    @Autowired
    private CursoService cursoService;

    @PostMapping("/post")
    public ResponseEntity criarCurso(@RequestBody CursoDTO cursoDTO){
        this.cursoService.criarCurso(cursoDTO);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/get/{curso-id}")
    public Curso acharCursoPorId(@PathVariable("curso-id") Long id){
       return  this.cursoService.acharCursoPorId(id).get();

    }
}
