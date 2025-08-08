package com.alura_blog.api.blog.controller;

import com.alura_blog.api.blog.dto.requisicao.TopicoDTO;

import com.alura_blog.api.blog.dto.resposta.TopicoResponse;
import com.alura_blog.api.blog.model.Topico;
import com.alura_blog.api.blog.service.TopicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/topico")
public class TopicoController {
    @Autowired
    private TopicoService topicoService;
    @PostMapping("/post")
    public void criarTopico(@RequestBody TopicoDTO topicoDTO){
        this.topicoService.criarTopico(topicoDTO);
    }
    @GetMapping("/get/{topico-id}")
    public TopicoResponse acharTopicoPorId(@PathVariable("topico-id") Long id){
        return topicoService.acharTopicoPorId(id);
    }

    @GetMapping("/get/topicos")
    public ResponseEntity<List<TopicoResponse>> acharTodosTopicos(){
        return ResponseEntity.ok(this.topicoService.acharTodosTopicos());
    }
    @GetMapping("/get/topicos/10asc")
    public ResponseEntity<Page<Topico>> acharTop10TopicosDataCriacaoAsc(@PageableDefault Pageable page){
        return ResponseEntity.ok(this.topicoService.acharTop10TopicosDataCriacaoAsc(page));
    }

    @GetMapping("/get/topicos/{nomecurso}")
    public ResponseEntity<List<Topico>> acharTopicoPorNomeCurso(@PathVariable("nomecurso") String nomeCurso){
        return ResponseEntity.ok(this.topicoService.acharTopicoPorNomeCurso(nomeCurso));

    }
    @GetMapping("/delete/topico/{topico-id}")
    public ResponseEntity<Object> deleteTopicoPoriD(@PathVariable("topico-id") Long topicoId){
        this.topicoService.deleteTopicoPorId(topicoId);
        return ResponseEntity.ok().build();

    }
}
