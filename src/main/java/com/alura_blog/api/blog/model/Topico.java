package com.alura_blog.api.blog.model;

import com.alura_blog.api.blog.dto.requisicao.TopicoDTO;
import com.alura_blog.api.blog.enums.Estado;
import jakarta.persistence.*;

import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.List;
@Entity
public class Topico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String titulo;
    @Column(nullable = false,length = 500)
    private String mensagem;
    @CreatedDate
    private LocalDateTime dataCriacao;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Estado estado;
    @Column(nullable = false)
    private String autor;
    @ManyToOne(fetch = FetchType.EAGER)
    private Curso curso;
    @OneToMany(mappedBy = "topico",fetch = FetchType.EAGER)
    private List<Resposta> respostas;

    public Topico(TopicoDTO topicoDTO, Curso curso){
        this.titulo = topicoDTO.titulo();
        this.mensagem = topicoDTO.mensagem();
        this.dataCriacao = topicoDTO.dataCriacao();
        this.estado = topicoDTO.estado();
        this.autor = topicoDTO.autor();
        this.curso = curso;
    }

    public Topico(){}

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getMensagem() {
        return mensagem;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public Estado getEstado() {
        return estado;
    }

    public String getAutor() {
        return autor;
    }

    public Curso getCurso() {
        return curso;
    }

    public List<Resposta> getRespostas() {
        return respostas;
    }
}
