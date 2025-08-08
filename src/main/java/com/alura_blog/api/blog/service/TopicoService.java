package com.alura_blog.api.blog.service;

import com.alura_blog.api.blog.dto.requisicao.TopicoDTO;
import com.alura_blog.api.blog.dto.resposta.TopicoResponse;
import com.alura_blog.api.blog.model.Curso;
import com.alura_blog.api.blog.model.Topico;
import com.alura_blog.api.blog.repository.CursoRepository;
import com.alura_blog.api.blog.repository.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class TopicoService {
    @Autowired
    private TopicoRepository topicoRepository;
    @Autowired
    private CursoRepository cursoRepository;

    public void criarTopico(TopicoDTO topicoDTO){
        Optional<Curso> curso = this.cursoRepository.findById(topicoDTO.cursoId());
        Topico topico = new Topico(topicoDTO,curso.get());
        this.topicoRepository.save(topico);
    }
    public void desativarTopico(){}
    public TopicoResponse acharTopicoPorId(Long id){
        Optional<Topico> topico = this.topicoRepository.findById(id);
        return  new TopicoResponse(topico.get());
    }
    public List<TopicoResponse> acharTodosTopicos(){
        return this.topicoRepository.findAll().stream().map(TopicoResponse::new).toList();
    }
    public Page<Topico> acharTop10TopicosDataCriacaoAsc(@PageableDefault Pageable page){
        return this.topicoRepository.findTop10OrderByDataCriacao(page);
    }
    public List<Topico> acharTopicoPorNomeCurso(String nome){
        return this.topicoRepository.findByCursoByNome(nome);
    }

    public void deleteTopicoPorId(Long topicoId){
        this.topicoRepository.deleteById(topicoId);

    }




}
